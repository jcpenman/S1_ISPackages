package STEPS_UI_Student.CourseDetails;

// -----( IS Java Code Template v1.2
// -----( CREATED: 28/02/2014 12:32:23 GMT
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




	public static final void convertEmptyFlagToNull (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(convertEmptyFlagToNull)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] object:0:required input
		// [o] field:0:required output
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Object	input = IDataUtil.get( pipelineCursor, "input" );
		pipelineCursor.destroy();
		
			String output = "";  
			String ip = String.valueOf(input).trim();
		
			if ( ip.length() < 2  )  {
				output = ip;
			} 
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "output", output );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}
}

