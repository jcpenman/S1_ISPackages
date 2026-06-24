package STEPS_UI_Student.Income;

// -----( IS Java Code Template v1.2
// -----( CREATED: 25/01/2013 09:59:06 GMT
// -----( ON-HOST: saas20

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.text.NumberFormat;
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void calculateHouseholdIncome (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(calculateHouseholdIncome)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [o] field:0:required HouseholdIncome
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		String householdIncome_string = "0.00";
		Double householdIncome = 0.00d;
		Double benOneIncomePence = 0.00;
		Double benTwoIncomePence = 0.00;
		
			// BenOneIncome
			IData	BenOneIncome = IDataUtil.getIData( pipelineCursor, "BenOneIncome" );
			if ( BenOneIncome != null)
			{
				IDataCursor BenOneIncomeCursor = BenOneIncome.getCursor();
					String	paye_income_b1 = IDataUtil.getString( BenOneIncomeCursor, "paye_income" );
					String	self_employment_b1 = IDataUtil.getString( BenOneIncomeCursor, "self_employment" );
					String	pension_b1 = IDataUtil.getString( BenOneIncomeCursor, "pension" );
					String	benefit_b1 = IDataUtil.getString( BenOneIncomeCursor, "benefit" );
					String	nat_savings_income_b1 = IDataUtil.getString( BenOneIncomeCursor, "nat_savings_income" );
					String	bank_interest_b1 = IDataUtil.getString( BenOneIncomeCursor, "bank_interest" );
					String	dividend_b1 = IDataUtil.getString( BenOneIncomeCursor, "dividend" );
					String	other_income_b1 = IDataUtil.getString( BenOneIncomeCursor, "other_income" );
					String	property_b1 = IDataUtil.getString( BenOneIncomeCursor, "property" );
					String	working_tax_credit_b1 = IDataUtil.getString( BenOneIncomeCursor, "working_tax_credit" );
					String	other_deduct_b1 = IDataUtil.getString( BenOneIncomeCursor, "other_deduct" );
				BenOneIncomeCursor.destroy();
				Double paye_income_b1_pence = Double.parseDouble(paye_income_b1);
				Double self_employment_b1_pence = Double.parseDouble(self_employment_b1);
				Double pension_b1_pence = Double.parseDouble(pension_b1);
				Double benefit_b1_pence = Double.parseDouble(benefit_b1);
				Double nat_savings_income_b1_pence = Double.parseDouble(nat_savings_income_b1);
				Double bank_interest_b1_pence = Double.parseDouble(bank_interest_b1);
				Double dividend_b1_pence = Double.parseDouble(dividend_b1);
				Double other_income_b1_pence = Double.parseDouble(other_income_b1);
				Double property_b1_pence = Double.parseDouble(property_b1);
				Double working_tax_credit_b1_pence = Double.parseDouble(working_tax_credit_b1);
				Double other_deduct_b1_pence = Double.parseDouble(other_deduct_b1);
				benOneIncomePence = paye_income_b1_pence + self_employment_b1_pence + pension_b1_pence + benefit_b1_pence
								+ nat_savings_income_b1_pence + bank_interest_b1_pence + dividend_b1_pence
								+ other_income_b1_pence + property_b1_pence + working_tax_credit_b1_pence
								- other_deduct_b1_pence;
			}
		
			// BenTwoIncome
			IData	BenTwoIncome = IDataUtil.getIData( pipelineCursor, "BenTwoIncome" );
			if ( BenTwoIncome != null)
			{
				IDataCursor BenTwoIncomeCursor = BenTwoIncome.getCursor();
					String	paye_income_b2 = IDataUtil.getString( BenTwoIncomeCursor, "paye_income" );
					String	self_employment_b2 = IDataUtil.getString( BenTwoIncomeCursor, "self_employment" );
					String	pension_b2 = IDataUtil.getString( BenTwoIncomeCursor, "pension" );
					String	benefit_b2 = IDataUtil.getString( BenTwoIncomeCursor, "benefit" );
					String	nat_savings_income_b2 = IDataUtil.getString( BenTwoIncomeCursor, "nat_savings_income" );
					String	bank_interest_b2 = IDataUtil.getString( BenTwoIncomeCursor, "bank_interest" );
					String	dividend_b2 = IDataUtil.getString( BenTwoIncomeCursor, "dividend" );
					String	other_income_b2 = IDataUtil.getString( BenTwoIncomeCursor, "other_income" );
					String	other_deduct_b2 = IDataUtil.getString( BenTwoIncomeCursor, "other_deduct" );
					String	property_b2 = IDataUtil.getString( BenTwoIncomeCursor, "property" );
					String	working_tax_credit_b2 = IDataUtil.getString( BenTwoIncomeCursor, "working_tax_credit" );
				BenTwoIncomeCursor.destroy();
				Double paye_income_b2_pence = Double.parseDouble(paye_income_b2);
				Double self_employment_b2_pence = Double.parseDouble(self_employment_b2);
				Double pension_b2_pence = Double.parseDouble(pension_b2);
				Double benefit_b2_pence = Double.parseDouble(benefit_b2);
				Double nat_savings_income_b2_pence = Double.parseDouble(nat_savings_income_b2);
				Double bank_interest_b2_pence = Double.parseDouble(bank_interest_b2);
				Double dividend_b2_pence = Double.parseDouble(dividend_b2);
				Double other_income_b2_pence = Double.parseDouble(other_income_b2);
				Double property_b2_pence = Double.parseDouble(property_b2);
				Double working_tax_credit_b2_pence = Double.parseDouble(working_tax_credit_b2);
				Double other_deduct_b2_pence = Double.parseDouble(other_deduct_b2);
				benTwoIncomePence = paye_income_b2_pence + self_employment_b2_pence + pension_b2_pence + benefit_b2_pence
								+ nat_savings_income_b2_pence + bank_interest_b2_pence + dividend_b2_pence
								+ other_income_b2_pence + property_b2_pence + working_tax_credit_b2_pence
								- other_deduct_b2_pence;
			}
		
		Double householdIncomePence =  (benOneIncomePence + benTwoIncomePence);
		
		try {
			NumberFormat numberFormat = NumberFormat.getInstance();
			numberFormat.setMinimumIntegerDigits(1);
			numberFormat.setMinimumFractionDigits(2);
			numberFormat.setMaximumFractionDigits(2);
			numberFormat.setGroupingUsed(false);
		
			householdIncome_string = numberFormat.format(householdIncomePence);
		} catch (NumberFormatException nfe) {
			com.wm.util.JournalLogger.log(	com.wm.util.JournalLogger.INFO,
							com.wm.util.JournalLogger.FAC_FLOW_SVC,
							com.wm.util.JournalLogger.ERROR,
							nfe.toString());
		}
		
		
		pipelineCursor.destroy();
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "HouseholdIncome", householdIncome_string );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void checkAllIncomeDocumentsReceived (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(checkAllIncomeDocumentsReceived)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [o] object:0:required documentsReceived
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		Boolean documentsReceived = false;
			// BenefactorIncome
			IData	BenefactorIncome = IDataUtil.getIData( pipelineCursor, "BenefactorIncome" );
			if ( BenefactorIncome != null)
			{
				IDataCursor BenefactorIncomeCursor = BenefactorIncome.getCursor();
					Boolean	p60_req = (Boolean)IDataUtil.get( BenefactorIncomeCursor, "p60_req" );
					Boolean	sched_d_req = (Boolean)IDataUtil.get( BenefactorIncomeCursor, "sched_d_req" );
					Boolean	sched_a_req = (Boolean)IDataUtil.get( BenefactorIncomeCursor, "sched_a_req" );
					Boolean	pension_cb = (Boolean)IDataUtil.get( BenefactorIncomeCursor, "pension_cb" );
					Boolean	benefit_cb = (Boolean)IDataUtil.get( BenefactorIncomeCursor, "benefit_cb" );
					Boolean	other_deducts_cb = (Boolean)IDataUtil.get( BenefactorIncomeCursor, "other_deducts_cb" );
				BenefactorIncomeCursor.destroy();
		
				documentsReceived = !(p60_req || sched_d_req || sched_a_req || pension_cb || benefit_cb || other_deducts_cb);
			}
		pipelineCursor.destroy();
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "documentsReceived", documentsReceived );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void checkBenefactorNoIncome (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(checkBenefactorNoIncome)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [o] object:0:required hasNoIncome
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		String	paye_income = "";
		String	self_employment = "";
		String	pension = "";
		String	benefit = "";
		String	nat_savings_income = "";
		String	bank_interest = "";
		String	dividend = "";
		String	property = "";
		String	working_tax_credit = "";
		String	other_income = "";
		String	other_deduct = "";
		
			// BenefactorIncome
			IData	BenefactorIncome = IDataUtil.getIData( pipelineCursor, "BenefactorIncome" );
			if ( BenefactorIncome != null)
			{
				IDataCursor BenefactorIncomeCursor = BenefactorIncome.getCursor();
					paye_income = IDataUtil.getString( BenefactorIncomeCursor, "paye_income" );
					self_employment = IDataUtil.getString( BenefactorIncomeCursor, "self_employment" );
					pension = IDataUtil.getString( BenefactorIncomeCursor, "pension" );
					benefit = IDataUtil.getString( BenefactorIncomeCursor, "benefit" );
					nat_savings_income = IDataUtil.getString( BenefactorIncomeCursor, "nat_savings_income" );
					bank_interest = IDataUtil.getString( BenefactorIncomeCursor, "bank_interest" );
					dividend = IDataUtil.getString( BenefactorIncomeCursor, "dividend" );
					property = IDataUtil.getString( BenefactorIncomeCursor, "property" );
					working_tax_credit = IDataUtil.getString( BenefactorIncomeCursor, "working_tax_credit" );
					other_income = IDataUtil.getString( BenefactorIncomeCursor, "other_income" );
					other_deduct = IDataUtil.getString( BenefactorIncomeCursor, "other_deduct" );
				BenefactorIncomeCursor.destroy();
			}
		pipelineCursor.destroy();
		boolean incomeFound = false;
		
		if(!paye_income.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!self_employment.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!pension.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!benefit.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!nat_savings_income.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!bank_interest.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!dividend.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!property.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!working_tax_credit.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!other_income.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		if(!other_deduct.equalsIgnoreCase("0.00")) {
			incomeFound = true;
		}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		Boolean hasNoIncome = !incomeFound;
		IDataUtil.put( pipelineCursor_1, "hasNoIncome", hasNoIncome );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}
}

