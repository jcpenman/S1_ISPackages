package STEPS_UI_Student.Loan;

// -----( IS Java Code Template v1.2
// -----( CREATED: 23/04/2014 11:22:44 BST
// -----( ON-HOST: saas20

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void compareContactAddresses (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(compareContactAddresses)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required contactOneAddrLineOne
		// [i] field:0:required contactOneAddrLineTwo
		// [i] field:0:required contactOneAddrLineThree
		// [i] field:0:required contactTwoAddrLineOne
		// [i] field:0:required contactTwoAddrLineTwo
		// [i] field:0:required contactTwoAddrLineThree
		// [o] object:0:required isDistinct
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	contactOneAddrLineOne = IDataUtil.getString( pipelineCursor, "contactOneAddrLineOne" );
			String	contactOneAddrLineTwo = IDataUtil.getString( pipelineCursor, "contactOneAddrLineTwo" );
			String	contactOneAddrLineThree = IDataUtil.getString( pipelineCursor, "contactOneAddrLineThree" );
			String	contactTwoAddrLineOne = IDataUtil.getString( pipelineCursor, "contactTwoAddrLineOne" );
			String	contactTwoAddrLineTwo = IDataUtil.getString( pipelineCursor, "contactTwoAddrLineTwo" );
			String	contactTwoAddrLineThree = IDataUtil.getString( pipelineCursor, "contactTwoAddrLineThree" );
		
		pipelineCursor.destroy();
		
			Boolean isDistinct = true;
			Boolean isLineOne = false;
			Boolean isLineTwo = false;
			Boolean isLineThree = false;
		
			contactOneAddrLineOne = contactOneAddrLineOne.trim();
			contactTwoAddrLineOne = contactTwoAddrLineOne.trim();
			contactOneAddrLineTwo = contactOneAddrLineTwo.trim();
			contactTwoAddrLineTwo = contactTwoAddrLineTwo.trim();
			contactOneAddrLineThree = contactOneAddrLineThree.trim();
			contactTwoAddrLineThree = contactTwoAddrLineThree.trim();
		
			if ( (contactOneAddrLineOne.equalsIgnoreCase(contactTwoAddrLineOne) )) { 
				isLineOne = true;	
			}		
		
			if ( (contactOneAddrLineTwo.equalsIgnoreCase(contactTwoAddrLineTwo) )) { 
				isLineTwo = true;	
			}		
		
			if ( (contactOneAddrLineThree.equalsIgnoreCase(contactTwoAddrLineThree) )) { 
				isLineThree = true;	
			}		
		
			if (isLineOne && isLineTwo && isLineThree ){
				isDistinct = false;
			}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "isDistinct", isDistinct );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void concatContactAddressLines (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(concatContactAddressLines)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required addrL1
		// [i] field:0:required addrL2
		// [i] field:0:required addrL3
		// [o] field:0:required address
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	addrL1 = IDataUtil.getString( pipelineCursor, "addrL1" );
			String	addrL2 = IDataUtil.getString( pipelineCursor, "addrL2" );
			String	addrL3 = IDataUtil.getString( pipelineCursor, "addrL3" );
		pipelineCursor.destroy();
		
		if(addrL1 == null) {
			addrL1 = "";
		} else {
			addrL1 = addrL1.trim() + " ";
		}
		
		if(addrL2 == null) {
			addrL2 = "";
		} else {
			addrL2 = addrL2.trim() + " ";
		}
		
		if(addrL3 == null) {
			addrL3 = "";
		} else {
			addrL3 = addrL3;
		}
		
		String address = (addrL1 + addrL2 + addrL3).trim();
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "address", address );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void identifySlcSentStatus (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(identifySlcSentStatus)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required loan_ass_status
		// [i] field:0:required loan_app_status
		// [i] field:0:required old_loan_ass_status
		// [i] field:0:required old_loan_app_status
		// [i] field:0:required old_loan_slc1_sent
		// [i] field:0:required old_loan_slc2_sent
		// [o] field:0:required error_boolean
		// [o] field:0:required error_text
		// [o] field:0:required slc1_sent
		// [o] field:0:required slc2_sent
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	loan_ass_status = IDataUtil.getString( pipelineCursor, "loan_ass_status" );
			String	loan_app_status = IDataUtil.getString( pipelineCursor, "loan_app_status" );
			String	old_loan_ass_status = IDataUtil.getString( pipelineCursor, "old_loan_ass_status" );
			String	old_loan_app_status = IDataUtil.getString( pipelineCursor, "old_loan_app_status" );
			String	old_loan_slc1_sent = IDataUtil.getString( pipelineCursor, "old_loan_slc1_sent" );
			String	old_loan_slc2_sent = IDataUtil.getString( pipelineCursor, "old_loan_slc2_sent" );
		
			String slc1_sent = old_loan_slc1_sent;
			String slc2_sent = old_loan_slc2_sent;
			String error_boolean = "false";
			String error_text = "";
		
			try{
		
				if (loan_ass_status.equalsIgnoreCase("C") || loan_app_status.equalsIgnoreCase("C") ){
					if (loan_app_status.equalsIgnoreCase("C") && !loan_app_status.equalsIgnoreCase(old_loan_app_status) ){
						if (loan_ass_status.equalsIgnoreCase("S") || loan_ass_status.equalsIgnoreCase("C") || loan_ass_status == null ){
							slc1_sent = "N";
							slc2_sent = "N";
						}
					} else if ( loan_ass_status.equalsIgnoreCase("C") && !loan_ass_status.equalsIgnoreCase(old_loan_ass_status) ) {
						if (loan_app_status.equalsIgnoreCase("S") || loan_app_status.equalsIgnoreCase("C") || loan_app_status == null ){
							slc1_sent = "N";
							slc2_sent = "N";
						}
					}		
				}
			
			} catch (Exception e) {
				error_boolean = "true";
				error_text = "Error: " + e.getMessage();
			}
		
			// pipeline
			IDataUtil.put( pipelineCursor, "error_boolean", error_boolean );
			IDataUtil.put( pipelineCursor, "error_text", error_text );
			IDataUtil.put( pipelineCursor, "slc1_sent", slc1_sent );
			IDataUtil.put( pipelineCursor, "slc2_sent", slc2_sent );
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void validateAmounts (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(validateAmounts)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] object:0:required maximumAmount
		// [i] field:0:required amount
		// [o] object:0:required isValidAmount
		// [o] field:0:required validateAmountMessage
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Boolean maximumAmount = (Boolean)IDataUtil.get( pipelineCursor, "maximumAmount" );
			String	amount = IDataUtil.getString( pipelineCursor, "amount" );
		pipelineCursor.destroy();
		
		Boolean isValidAmount = true;
		String validateAmountMessage = "";
		
		if(amount != null && !"".equalsIgnoreCase(amount)) {
			Integer amt = Integer.parseInt(amount);
			if(maximumAmount) {
				isValidAmount = false;
				validateAmountMessage = " amount cannot be entered with the Maximum Amount checked.";
			} else { // maximumAmount == false
				if(amt >= 0) {
					isValidAmount = true;
				} else { // amt < 0
					isValidAmount = false;
					validateAmountMessage = " amount must be greater than or equal to zero.";
				}
			}
		} else {
			if(maximumAmount) {
				isValidAmount = true;
			} else { // maximumAmount == false
				isValidAmount = false;
				validateAmountMessage = " amount must be entered if Maximum Amount is not checked.";
			}
		}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "isValidAmount", isValidAmount );
		IDataUtil.put( pipelineCursor_1, "validateAmountMessage", validateAmountMessage );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}
}

