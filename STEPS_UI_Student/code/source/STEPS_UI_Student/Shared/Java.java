package STEPS_UI_Student.Shared;

// -----( IS Java Code Template v1.2
// -----( CREATED: 04/01/2012 10:53:59 GMT
// -----( ON-HOST: saas20

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.io.*;
import java.text.*;
import com.wm.util.*;
import uk.gov.saas.steps.util.*;
import java.util.regex.*;
import java.math.BigDecimal;
import com.webmethods.sc.directory.*;
import java.util.*;
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void compareDates (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(compareDates)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] object:0:required dateToCompare
		// [i] object:0:required comparisonDate
		// [o] field:0:required relation
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Date	dateToCompare = (Date)IDataUtil.get( pipelineCursor, "dateToCompare" );
			Date	comparisonDate = (Date)IDataUtil.get( pipelineCursor, "comparisonDate" );
		pipelineCursor.destroy();
		String relation = null;
		if(dateToCompare != null && comparisonDate != null) {
			if(dateToCompare.before(comparisonDate)) {
				relation = "BEFORE";
			}
			else if(dateToCompare.equals(comparisonDate)) {
				relation = "SAME";
			}
			else {
				relation = "AFTER";
			}
		} else {
			relation = "NULL";
		}
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "relation", relation );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void getAge (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getAge)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] object:0:required date_in
		// [o] field:0:required Years
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Date	date_in = (Date)IDataUtil.get( pipelineCursor, "date_in" );
		pipelineCursor.destroy();
			int age = 0;
		
		if (date_in != null) {
			GregorianCalendar cal = new GregorianCalendar();
			cal.setTime(date_in);
			Calendar now = new GregorianCalendar();
		
			age = now.get(Calendar.YEAR) - cal.get(Calendar.YEAR);
		
			if((cal.get(Calendar.MONTH) > now.get(Calendar.MONTH))
				|| (cal.get(Calendar.MONTH) == now.get(Calendar.MONTH) 
				&& cal.get(Calendar.DAY_OF_MONTH) > now.get(Calendar.DAY_OF_MONTH)))
				{
					age--;
				}
		} else {
			age = 0;
		}
			String string_out = null;
		try {
			Integer i = new Integer(age);
			string_out = i.toString();
		} catch (Exception e) {
			com.wm.util.JournalLogger.log(	com.wm.util.JournalLogger.INFO,
						com.wm.util.JournalLogger.FAC_FLOW_SVC,
						com.wm.util.JournalLogger.WARNING,
						"STEPS_UI.STEPS_UI.Shared_Resource.Java.getAge: Exception thrown - " + e.toString());
		}
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "Years", string_out );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void getAgeAtDate (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getAgeAtDate)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] object:0:required dateOfBirth
		// [i] object:0:required otherDate
		// [o] field:0:required Years
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Date dateOfBirth = (Date)IDataUtil.get( pipelineCursor, "dateOfBirth" );
			Date otherDate = (Date)IDataUtil.get( pipelineCursor, "otherDate" );
		pipelineCursor.destroy();
		
			int age = 0;
		
		if (dateOfBirth != null) {
			GregorianCalendar cal = new GregorianCalendar();
			cal.setTime(dateOfBirth);
			Calendar other = new GregorianCalendar();
			other.setTime(otherDate);
			age = other.get(Calendar.YEAR) - cal.get(Calendar.YEAR);
		
			if((cal.get(Calendar.MONTH) > other.get(Calendar.MONTH))
				|| (cal.get(Calendar.MONTH) == other.get(Calendar.MONTH) 
				&& cal.get(Calendar.DAY_OF_MONTH) > other.get(Calendar.DAY_OF_MONTH)))
				{
					age--;
				}
		} else {
			age = 0;
		}
			String string_out = null;
		try {
			Integer i = new Integer(age);
			string_out = i.toString();
		} catch (Exception e) {
			com.wm.util.JournalLogger.log(	com.wm.util.JournalLogger.INFO,
						com.wm.util.JournalLogger.FAC_FLOW_SVC,
						com.wm.util.JournalLogger.WARNING,
						"STEPS_UI.STEPS_UI.Shared_Resource.Java.getAgeAtDate: Exception thrown - " + e.toString());
		}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "Years", string_out );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void getDateDifference (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getDateDifference)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] object:0:required date1
		// [i] object:0:required date2
		// [o] field:0:required difference
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Date	date1 = (Date)IDataUtil.get( pipelineCursor, "date1" );
			Date	date2 = (Date)IDataUtil.get( pipelineCursor, "date2" );
		pipelineCursor.destroy();
		
		long diff = ((date2.getTime() - date1.getTime()) / (1000*60*60*24));
		
		String difference = Long.toString(diff);
		
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "difference", difference );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void isFieldNullOrEmpty (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(isFieldNullOrEmpty)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] object:0:required checkField
		// [o] object:0:required isNullOrEmpty
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Object	checkField = IDataUtil.get( pipelineCursor, "checkField" );
		pipelineCursor.destroy();
		
		Boolean isNullOrEmpty = false;
		
		try {
			
			String field = (String)checkField;
		
			if(checkField==null) {
				isNullOrEmpty = true;
			} else if(field.equals("")) {
				isNullOrEmpty = true;
			} else {
				isNullOrEmpty = false;
			}
		} catch (Exception e) {
			isNullOrEmpty = true;
		}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "isNullOrEmpty", isNullOrEmpty );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void isUserInRole (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(isUserInRole)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required userID
		// [i] field:0:required roleName
		// [o] field:0:required isUserInRole
		
		// Pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		String	userID = IDataUtil.getString( pipelineCursor, "userID" );
		String	roleName = IDataUtil.getString( pipelineCursor, "roleName" );
		String isUserInRole = "false";
		
		if (userID==null) userID = "";
		if (roleName==null) roleName = "";
		
		//Establish the roles the user is a member of
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryPrincipal user = ids.lookupPrincipalByName(userID, IDirectoryPrincipal.TYPE_USER);
		if(user!=null)
		{
			java.util.List<IDirectoryRole> roles = ids.getRoleMembership(user.getID());
		
			//Iterate the roles looking for a match
			Iterator<IDirectoryRole> iter = roles.iterator();
			while(iter.hasNext())
			{
				IDirectoryRole role = iter.next();
				//If a match is found change isUserInRole to true
				if(roleName!=null&&role.getName().equalsIgnoreCase(roleName))
				{
					isUserInRole = "true";
				}
			}
		}
		
		IDataUtil.put( pipelineCursor, "isUserInRole", isUserInRole );
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}
}

