package STEPS_UI_Student.Award;

// -----( IS Java Code Template v1.2
// -----( CREATED: 14/12/2011 14:06:23 GMT
// -----( ON-HOST: saas20

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.io.*;
import java.text.*;
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void addNumericalStrings (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(addNumericalStrings)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required stringOne
		// [i] field:0:required stringTwo
		// [o] field:0:required result
		// pipeline
		// Adds numerical strings
		IDataCursor pipelineCursor = pipeline.getCursor();
		String	string1 = IDataUtil.getString( pipelineCursor, "stringOne" );
		String	string2 = IDataUtil.getString( pipelineCursor, "stringTwo" );
		
		String result = "0";
		
		try {
		
			float firstNumber = Float.parseFloat(string1);
			float secondNumber = Float.parseFloat(string2);
		
			float floatResult = firstNumber + secondNumber;
		
		        result = String.valueOf(floatResult);
		
		} catch (Exception e) {
			result = "Error "+ e.getMessage();
		}
		
		IDataUtil.put( pipelineCursor, "result", result );
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void isNumericalStringGreaterThan (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(isNumericalStringGreaterThan)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required stringOne
		// [i] field:0:required stringTwo
		// [o] field:0:required result
		// [o] field:0:required errorMessage
		// pipeline
		// Returns true if the first number is greater than the second number
		IDataCursor pipelineCursor = pipeline.getCursor();
		String	string1 = IDataUtil.getString( pipelineCursor, "stringOne" );
		String	string2 = IDataUtil.getString( pipelineCursor, "stringTwo" );
		
		String result = "false";
		String errorMessage = "";
		
		try {
			float firstNumber = Float.parseFloat(string1);
			float secondNumber = Float.parseFloat(string2);
		
			if (firstNumber > secondNumber ){
			     result = "true";
			} 
		} catch (Exception e) {
			result = "true";
			errorMessage = "Error with entered values: " + e.getMessage();
		}
		
		IDataUtil.put( pipelineCursor, "result", result );
		IDataUtil.put( pipelineCursor, "errorMessage", errorMessage );
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void subtractNumericalStrings (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(subtractNumericalStrings)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required stringOne
		// [i] field:0:required stringTwo
		// [o] field:0:required result
		// pipeline
		// Substract numerical strings
		// Returns 0 if value is negative
		IDataCursor pipelineCursor = pipeline.getCursor();
		String	string1 = IDataUtil.getString( pipelineCursor, "stringOne" );
		String	string2 = IDataUtil.getString( pipelineCursor, "stringTwo" );
		
		String result = "0";
		
		try {
		
			float firstNumber = Float.parseFloat(string1);
			float secondNumber = Float.parseFloat(string2);
		
			float floatResult = firstNumber - secondNumber;
		
			if (floatResult > 0 ){		  
			        result = String.valueOf(floatResult);
			} 
		
			IDataUtil.put( pipelineCursor, "result", result);
			pipelineCursor.destroy();
		
		} catch (Exception e) {
			result = "Error "+ e.getMessage();
			IDataUtil.put( pipelineCursor, "result", result );
			pipelineCursor.destroy();
		}
		
		
		
		
		
		// --- <<IS-END>> ---

                
	}
}

