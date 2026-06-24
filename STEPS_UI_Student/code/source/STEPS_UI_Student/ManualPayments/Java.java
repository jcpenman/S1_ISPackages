package STEPS_UI_Student.ManualPayments;

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.text.DateFormat;
import java.util.Collections;
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void checkDebtAndContrib (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(checkDebtAndContrib)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required GrossAmount
		// [i] field:0:required Debt
		// [i] field:0:required Contrib
		// [i] field:0:required deltaDebt
		// [i] field:0:required deltaContrib
		// [i] recref:0:required OutstandingMonies STEPS_UI_Student.ManualPayments.Documents:OutstandingMonies
		// [o] object:0:required isValidDebtAndContrib
		// [o] field:1:required messages
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		Double GrossAmount = Double.parseDouble(IDataUtil.getString( pipelineCursor, "GrossAmount" ));
		Double deltaDebt = Double.parseDouble(IDataUtil.getString( pipelineCursor, "deltaDebt" ));
		Double deltaContrib = Double.parseDouble(IDataUtil.getString( pipelineCursor, "deltaContrib" ));
		Double Debt = Double.parseDouble(IDataUtil.getString( pipelineCursor, "Debt" ));
		Double Contrib = Double.parseDouble(IDataUtil.getString( pipelineCursor, "Contrib" ));
		Double Overpayment = 0.00;
		Double OutstandingContribution = 0.00;
		IData	OutstandingMonies = IDataUtil.getIData( pipelineCursor, "OutstandingMonies" );
		if ( OutstandingMonies != null)
		{
			IDataCursor OutstandingMoniesCursor = OutstandingMonies.getCursor();
			Overpayment = Double.parseDouble(IDataUtil.getString( OutstandingMoniesCursor, "Overpayment" ));
			OutstandingContribution = Double.parseDouble(IDataUtil.getString( OutstandingMoniesCursor, "Contribution" ));
			OutstandingMoniesCursor.destroy();
		}
		pipelineCursor.destroy();
		boolean isValidDebtAndContrib = true;
		String[] messages = null;
		ArrayList<String> tempMessages = new ArrayList<String>();
		
		if(deltaDebt > Overpayment) {
			isValidDebtAndContrib = false;
			//tempMessages.add("The amount for debt cannot be greater than the total Outstanding Overpayment");
			tempMessages.add("The debt recovered amount is greater than the student outstanding debt" + 
				" - please update before saving. The record has not been saved.");
		}
		
		if(deltaContrib > OutstandingContribution) {
			isValidDebtAndContrib = false;
			//tempMessages.add("The amount for contribution cannot be greater than the total Residual Contribution");
			tempMessages.add("The contribution entered is greater than the students residual contribution" + 
				" - please update before saving. The record has not been saved.");
		}
		
		if(!(Debt <= (GrossAmount - Contrib))) {
			isValidDebtAndContrib = false;
			//tempMessages.add("The debt amount must be less than or equal to the instalment amount minus the contribution portion");
			tempMessages.add("Debt plus contribution is greater than the instalment amount" + 
				" - please update before saving. The record has not been saved.");
		}
		
		if(!(Contrib <= (GrossAmount - Debt))) {
			isValidDebtAndContrib = false;
			tempMessages.add("The contribution amount must be less than or equal to the instalment amount minus the debt portion");
			
		}
		
		messages = new String[tempMessages.size()];
		for(int i = 0; i < tempMessages.size(); i++) {
			messages[i] = tempMessages.get(i);
		}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "isValidDebtAndContrib", isValidDebtAndContrib );
		IDataUtil.put( pipelineCursor_1, "messages", messages );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void filterPaymentDateByTermDates (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(filterPaymentDateByTermDates)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] recref:1:required Terms STEPS_UI_Student.CourseDetails.Documents:Term
		// [i] field:1:required unfilteredPaymentDates
		// [o] field:1:required PaymentDates
		// [o] field:0:required error_boolean
		// [o] field:0:required error_text
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		// Terms
			IData[]	Terms = IDataUtil.getIDataArray( pipelineCursor, "Terms" );
		String[] unfilteredPaymentDates = IDataUtil.getStringArray( pipelineCursor, "PaymentDates" );
		pipelineCursor.destroy();
		
		ArrayList<Date> FilteredPaymentDates = new ArrayList<Date>();
		HashSet dates = new HashSet();
		String[] PaymentDates = null;
		String error_boolean = "false";
		String error_text = "none";
		
		if ( Terms != null)	{
			try {
				DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
				
				Date start_date = null;
				Date end_date = null;
				
				for ( int i = 0; i < Terms.length; i++ )
				{
					IDataCursor TermsCursor = Terms[i].getCursor();
					if (i == 0 ) {
						start_date = df.parse(IDataUtil.getString( TermsCursor, "startDate" ));
					}			
					end_date = df.parse(IDataUtil.getString( TermsCursor, "endDate" ));
					TermsCursor.destroy();
		
				}		
						
				for(String paymentDate : unfilteredPaymentDates) {
		
					paymentDate = paymentDate.replace('-', '/');
		                        		
					Date date = df.parse(paymentDate);						
		
					boolean isWithinTerms = (date.equals(start_date) || date.after(start_date)) && (date.equals(end_date) || date.before(end_date));
					if(isWithinTerms) {
						dates.add(date);
					}			
							
				}
				FilteredPaymentDates.addAll(dates);
				PaymentDates = new String[FilteredPaymentDates.size()];
				for(int i = 0; i < FilteredPaymentDates.size(); i++) {
					PaymentDates[i] = df.format(FilteredPaymentDates.get(i));
				}
			} catch (Exception e) {
				error_boolean = "true";
				error_boolean = "Error filtering Payment Dates : " + e.toString();
			}
		}
			
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "PaymentDates", PaymentDates );
		IDataUtil.put( pipelineCursor_1, "error_boolean", error_boolean );
		IDataUtil.put( pipelineCursor_1, "error_text", error_text );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void getDoubleDifference (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getDoubleDifference)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required doubleOne
		// [i] field:0:required doubleTwo
		// [o] field:0:required doubleDifference
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Double	doubleOne = Double.parseDouble(IDataUtil.getString( pipelineCursor, "doubleOne" ));
			Double	doubleTwo = Double.parseDouble(IDataUtil.getString( pipelineCursor, "doubleTwo" ));
		pipelineCursor.destroy();
		Double doubleDifference = doubleOne - doubleTwo;
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "doubleDifference", doubleDifference.toString() );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void isCurrencyPositive (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(isCurrencyPositive)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required currency_in
		// [o] object:0:required isPositive
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	currency_in = IDataUtil.getString( pipelineCursor, "currency_in" );
		pipelineCursor.destroy();
		boolean isPositive = false;
		if(currency_in == null || currency_in.equals("")) {
			currency_in = "0";
		}
		Double number = new Double(currency_in);
		if(number >= 0) {
			isPositive = true;
		} else {
			isPositive = false;
		}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "isPositive", isPositive );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void sortPaymentDates (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(sortPaymentDates)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:1:required unsortedPaymentDates
		// [o] field:1:required PaymentDates
		// [o] field:0:required error_boolean
		// [o] field:0:required error_text
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String[]	unsortedPaymentDates = IDataUtil.getStringArray( pipelineCursor, "unsortedPaymentDates" );
		pipelineCursor.destroy();
		
		String error_boolean = "false";
		String error_text = "none";
		
		String[] PaymentDates = null;		
		if (unsortedPaymentDates != null) {
			PaymentDates = new String[unsortedPaymentDates.length];
			DateFormat sortableDateString = new SimpleDateFormat("yyyyMMdd");
			DateFormat dateString = new SimpleDateFormat("dd/MM/yyyy");
			ArrayList<String> dates = new ArrayList<String>();
		
			try {
				for(String s : unsortedPaymentDates) {
					String sortableDate = sortableDateString.format(dateString.parse(s));
					dates.add(sortableDate);
				}
				Collections.sort(dates);
				for(int i = 0; i < unsortedPaymentDates.length; i++) {
					PaymentDates[i] = dateString.format(sortableDateString.parse(dates.get(i)));
				}
			} catch(Exception e) {
				error_boolean = "true";
				error_text = "Error sorting Payment Dates" + e.toString();
			}
		}
				
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "PaymentDates", PaymentDates );
		IDataUtil.put( pipelineCursor_1, "error_boolean", error_boolean );
		IDataUtil.put( pipelineCursor_1, "error_text", error_text );
		pipelineCursor_1.destroy();
			
		// --- <<IS-END>> ---

                
	}
}

