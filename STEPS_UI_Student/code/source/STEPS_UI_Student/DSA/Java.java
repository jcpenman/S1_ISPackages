package STEPS_UI_Student.DSA;

// -----( IS Java Code Template v1.2
// -----( CREATED: 09/12/2011 12:02:02 GMT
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




	public static final void addLimitsForTotal (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(addLimitsForTotal)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required num1
		// [i] field:0:required num2
		// [i] field:0:required num3
		// [i] field:0:required num4
		// [o] field:0:required total
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();	
		
			String	num1 = IDataUtil.getString( pipelineCursor, "num1" );
			String	num2 = IDataUtil.getString( pipelineCursor, "num2" );
			String	num3 = IDataUtil.getString( pipelineCursor, "num3" );
			String	num4 = IDataUtil.getString( pipelineCursor, "num4" );
		
		pipelineCursor.destroy();
		
			Float firstFloat = new Float(num1);
			Float secondFloat = new Float(num2);
			Float thirdString = new Float(num3);
			Float fourthString = new Float(num4);
		
			float intTotal = firstFloat + secondFloat + thirdString + fourthString;
			String total = String.valueOf(intTotal);
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "total", total );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void checkPaidAmount (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(checkPaidAmount)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required paid_amount_in
		// [i] field:0:required max_amount_in
		// [o] field:0:required maxGreater
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();	
		
			String	paid = IDataUtil.getString( pipelineCursor, "paid_amount_in" );
			String	newAmount = IDataUtil.getString( pipelineCursor, "max_amount_in" );
		
		pipelineCursor.destroy();
		
			String maxGreater = "false";
			Float paidFloat = new Float(paid);
			Float amountFloat = new Float(newAmount);
		
			if(amountFloat >= paidFloat){
				maxGreater = "true"; 
			}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "maxGreater", maxGreater );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void updateLimitsForPartTime (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(updateLimitsForPartTime)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required percPartTime
		// [o] field:0:required error_boolean
		// [o] field:0:required error_text
		Double	DisabBasicMax = 0d;
		Double	DisabNonMedMax = 0d;
		Double	DisabEquipMax = 0d;
		Double	DisabTravMax = 0d;
		Double	percPartTime = 0d;
		String error_boolean = "";
		String error_text = "";
		try {
			// pipeline
			IDataCursor pipelineCursor = pipeline.getCursor();
				percPartTime = Double.parseDouble(IDataUtil.getString( pipelineCursor, "percPartTime" ));
				// allowanceStudLimits
				IData	allowanceStudLimits = IDataUtil.getIData( pipelineCursor, "allowanceStudLimits" );
				if ( allowanceStudLimits != null)
				{
					IDataCursor allowanceStudLimitsCursor = allowanceStudLimits.getCursor();
						DisabBasicMax = Double.parseDouble(IDataUtil.getString( allowanceStudLimitsCursor, "DisabBasicMax" ));
						DisabNonMedMax = Double.parseDouble(IDataUtil.getString( allowanceStudLimitsCursor, "DisabNonMedMax" ));
						DisabEquipMax = Double.parseDouble(IDataUtil.getString( allowanceStudLimitsCursor, "DisabEquipMax" ));
						DisabTravMax = Double.parseDouble(IDataUtil.getString( allowanceStudLimitsCursor, "DisabTravMax" ));
					allowanceStudLimitsCursor.destroy();
				}
			pipelineCursor.destroy();
		} catch (Exception e) {
			error_boolean = "true";
			error_text = e.toString();
		}
		
		if(percPartTime < 0 || percPartTime > 99 ) {
			error_boolean = "true";
			error_text = "Percentage is out of range";
		} else {
			error_boolean = "false";
			DisabBasicMax = (DisabBasicMax * percPartTime) / 100;
			DisabNonMedMax = (DisabNonMedMax * percPartTime) / 100;
			DisabEquipMax = (DisabEquipMax * percPartTime) / 100;
			DisabTravMax = (DisabTravMax * percPartTime) / 100;
		}
		
		String DisabBasicMax_String = "";
		String DisabNonMedMax_String = "";
		String DisabEquipMax_String = "";
		String DisabTravMax_String = "";
		
		try {
			DisabBasicMax_String = DisabBasicMax.toString();
			DisabNonMedMax_String = DisabNonMedMax.toString();
			DisabEquipMax_String = DisabEquipMax.toString();
			DisabTravMax_String = DisabTravMax.toString();
		} catch(Exception e) {
			error_boolean = "true";
			error_text = e.toString();
		}
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		
		// allowanceStudLimits
		IData	allowanceStudLimits_1 = IDataFactory.create();
		IDataCursor allowanceStudLimits_1Cursor = allowanceStudLimits_1.getCursor();
		IDataUtil.put( allowanceStudLimits_1Cursor, "DisabBasicMax", DisabBasicMax_String);
		IDataUtil.put( allowanceStudLimits_1Cursor, "DisabNonMedMax", DisabNonMedMax_String );
		IDataUtil.put( allowanceStudLimits_1Cursor, "DisabEquipMax", DisabEquipMax_String );
		IDataUtil.put( allowanceStudLimits_1Cursor, "DisabTravMax", DisabTravMax_String );
		allowanceStudLimits_1Cursor.destroy();
		IDataUtil.put( pipelineCursor_1, "allowanceStudLimits", allowanceStudLimits_1 );
		IDataUtil.put( pipelineCursor_1, "error_boolean", error_boolean );
		IDataUtil.put( pipelineCursor_1, "error_text", error_text );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}
}

