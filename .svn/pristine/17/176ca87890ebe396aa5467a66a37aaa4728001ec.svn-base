package STEPS_UI_Student.StudentDetails;

// -----( IS Java Code Template v1.2
// -----( CREATED: 23/05/2014 08:34:32 BST
// -----( ON-HOST: saas20

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---

public final class java

{
	// ---( internal utility methods )---

	final static java _instance = new java();

	static java _newInstance() { return new java(); }

	static java _cast(Object o) { return (java)o; }

	// ---( server methods )---




	public static final void isMobileValid (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(isMobileValid)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required mobileNumber
		// [o] field:0:required value
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	mobileNumber = IDataUtil.getString( pipelineCursor, "mobileNumber" );
		pipelineCursor.destroy();
		
		if(mobileNumber == null) {
			mobileNumber = "";
		}
		String value = "false";
		String patternMobile = "^\\+?[\\d -]*$";
		if(mobileNumber.matches(patternMobile)){
			value = "true";
		}
		
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "value", value );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}
}

