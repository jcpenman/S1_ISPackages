package STEPS_UI_Student.JointApp;

// -----( IS Java Code Template v1.2
// -----( CREATED: 29/09/2011 11:15:34 BST
// -----( ON-HOST: saas20

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.util.HashSet;
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void determineJACaseType (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(determineJACaseType)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required currentJACaseType
		// [i] field:0:required countSiblings
		// [i] field:0:required countParentChild
		// [o] object:0:required isValid
		// [o] field:0:required validationMessage
		// [o] field:0:required JACaseType
		// [o] field:0:required error_boolean
		// [o] field:0:required error_text
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String currentJACaseType = IDataUtil.getString( pipelineCursor, "currentJACaseType" );
			int countSiblings = Integer.parseInt(IDataUtil.getString( pipelineCursor, "countSiblings" ));
			int countParentChild = Integer.parseInt(IDataUtil.getString( pipelineCursor, "countParentChild" ));
		pipelineCursor.destroy();
		boolean isValid = false;
		String validationMessage = "";
		String JACaseType = "";
		String error_boolean = "false";
		String error_text = "";
		
		if(countParentChild > 0 && countSiblings == 0) {
			isValid = true;
			JACaseType = "P";
		} else if(countSiblings > 0 && countParentChild == 0) {
			isValid = true;
			JACaseType = "S";
		} else {
			isValid = false;
			validationMessage = "Unable to create a JA case for this student, as students with shared benefactor have incompatible JA types set.";
		}
		
		if(currentJACaseType != null && !(currentJACaseType.equalsIgnoreCase(""))) {
			if(JACaseType.equalsIgnoreCase("P") && currentJACaseType.equalsIgnoreCase("S")) {
				isValid = false;
				validationMessage = "Unable to create a JA case for this student, as students with shared benefactor have incompatible JA types set.";
			} else if(JACaseType.equalsIgnoreCase("S") && currentJACaseType.equalsIgnoreCase("P")) {
				isValid = false;
				validationMessage = "Unable to create a JA case for this student, as students with shared benefactor have incompatible JA types set.";
			}
		}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "isValid", isValid );
		IDataUtil.put( pipelineCursor_1, "validationMessage", validationMessage );
		IDataUtil.put( pipelineCursor_1, "JACaseType", JACaseType );
		IDataUtil.put( pipelineCursor_1, "error_boolean", error_boolean );
		IDataUtil.put( pipelineCursor_1, "error_text", error_text );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}
}

