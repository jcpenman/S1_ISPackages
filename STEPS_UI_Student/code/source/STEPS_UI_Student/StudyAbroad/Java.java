package STEPS_UI_Student.StudyAbroad;

// -----( IS Java Code Template v1.2
// -----( CREATED: 08/02/2016 15:45:42 GMT
// -----( ON-HOST: saas93

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.text.*;
import java.util.*;
import java.util.GregorianCalendar;
import java.text.ParseException;
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void checkStudyDatesValid (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(checkStudyDatesValid)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required startDate
		// [i] field:0:required endDate
		// [i] field:0:required session_code
		// [o] object:0:required isValid
		// [o] field:1:required validationMessages
		// [o] field:0:required error_boolean
		// [o] field:0:required error_text
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	startDate = IDataUtil.getString( pipelineCursor, "startDate" );
			String	endDate = IDataUtil.getString( pipelineCursor, "endDate" );
			String	session_code = IDataUtil.getString( pipelineCursor, "session_code" );
		pipelineCursor.destroy();
		
		Boolean isValid = true;
		ArrayList<String> messages = new ArrayList<String>();
		String[] validationMessages = null;
		String error_boolean = "false";
		String error_text = "";
		
		try {
		        if (startDate.equals(null) || endDate.equals(null)) {
		               isValid = false;
		               messages.add("Both date fields must be populated");
		        } else {    
		
		            int max_year = Integer.parseInt(session_code) + 2;
		            int min_year = Integer.parseInt(session_code) - 1;
		
		            String minimumDate = "31/12/" + String.valueOf(min_year);
		            String maximumDate = "01/08/" + String.valueOf(max_year);
		
		            Calendar calendar1 = Calendar.getInstance();     
		            Calendar calendar2 = Calendar.getInstance();     
		
		            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		            Date minDate = (Date)formatter.parse(minimumDate); 
		            Date maxDate = (Date)formatter.parse(maximumDate); 
		            Date startDt = (Date)formatter.parse(startDate); 
		            Date endDt = (Date)formatter.parse(endDate); 
		
		            calendar1.setTime(startDt);     
		            calendar2.setTime(endDt);       
		            long diffDays = (calendar2.getTimeInMillis() - calendar1.getTimeInMillis()) / (24 * 60 * 60 * 1000); 
		
		            if (!startDt.after(minDate) || !startDt.before(maxDate)) {
		                    isValid = false;
		                    messages.add("Start date must be after "+ minimumDate + " and before " + maximumDate);
		            } 
		
		            if (!endDt.after(minDate) || !endDt.before(maxDate)) {	
		                    isValid = false;
		                    messages.add("End date must be after "+ minimumDate + " and before " +  maximumDate);
		            }
		
		            if ( diffDays <= 0  ) {
		                    isValid = false;
		                    messages.add("End date cannot be the same as or before the start date");
		            } else if (diffDays > 365){	
		                    isValid = false;
		                    messages.add("End date cannot be more than a year after the start date");
		            }                                    
		        }
		
		} catch (Exception e) {
			error_boolean = "true";
			error_text = e.getMessage();
			isValid = false;
			messages.add("Error occurred with java function: STEPS_UI_Student.StudyAbroad.Java:checkStudyDatesValid");
		}
		
		int mesgSize = messages.size();
		int cnt = 0;
		
		if (mesgSize > 0 ) {
			validationMessages = new String[mesgSize];
			Iterator<String> msgIt = messages.iterator();
			while(msgIt.hasNext()) {
				validationMessages[cnt] = msgIt.next();
				cnt++;							
			}
		}
		
		/******************* Output the result ********************/
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "isValid", isValid );
		IDataUtil.put( pipelineCursor_1, "validationMessages", validationMessages );
		IDataUtil.put( pipelineCursor_1, "error_boolean", error_boolean );
		IDataUtil.put( pipelineCursor_1, "error_text", error_text );
		pipelineCursor_1.destroy();
		
			
		// --- <<IS-END>> ---

                
	}
}

