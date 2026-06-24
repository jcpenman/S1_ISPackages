package STEPS_UI_Student.Search;

// -----( IS Java Code Template v1.2
// -----( CREATED: 25/01/2017 14:22:52 GMT
// -----( ON-HOST: saas93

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




	public static final void createQuery (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(createQuery)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required stud_ref_no
		// [i] field:0:required slc_reference
		// [i] field:0:required nino
		// [i] field:0:required forenames
		// [i] field:0:required surname
		// [i] field:0:required dob
		// [i] field:0:required postcode
		// [i] field:0:required maxresults
		// [o] field:0:required query
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();   
			String	stud_ref_no = IDataUtil.getString( pipelineCursor, "stud_ref_no" );
			String	slc_reference = IDataUtil.getString( pipelineCursor, "slc_reference" );
			String	nino = IDataUtil.getString( pipelineCursor, "nino" );
			String	forenames = IDataUtil.getString( pipelineCursor, "forenames" );
			String	surname = IDataUtil.getString( pipelineCursor, "surname" );
			String	dob = IDataUtil.getString( pipelineCursor, "dob" );
			String	postcode = IDataUtil.getString( pipelineCursor, "postcode" );  
			String	maxresults = IDataUtil.getString( pipelineCursor, "maxresults" );  
		pipelineCursor.destroy();
		
			String query =  "select s.stud_ref_no, s.scottish_cand, s.ni_no, s.forenames, s.surname," +
					" s.dob as dob, sha.post_code from stud s, stud_home_addr sha where s.stud_ref_no = sha.stud_ref_no" +
					" and sha.end_date is null"; 
		
			if(	(stud_ref_no == null || stud_ref_no.equals("")) && 
				(slc_reference == null || slc_reference.equals("")) &&
				(nino == null || nino.equals("")) &&
				(forenames == null || forenames.equals("")) && 
				(surname == null || surname.equals("")) && 
				(dob == null || dob.equals("")) &&  
				(postcode == null || postcode.equals("")) ) {
				query = ""; 
			} else {
				if(stud_ref_no != null && !stud_ref_no.equals("") && stud_ref_no.contains("*")) {
					query += " and s.stud_ref_no LIKE '" + stud_ref_no.trim() + "'";}
				if(stud_ref_no != null && !stud_ref_no.equals("") && !stud_ref_no.contains("*")) {
					query += " and s.stud_ref_no = '" + stud_ref_no.trim() + "'";}
				if(slc_reference != null && !slc_reference.equals("")) {
					query += " and s.scottish_cand LIKE UPPER('" + slc_reference.trim() + "')";}
				if(nino != null && !nino.equals("")) {
					query += " and s.ni_no LIKE UPPER('" + nino + "')";}
				if(forenames != null && !forenames.equals("")) {
					// Escape apostrophes
					forenames = forenames.replaceAll("'", "\''");
					query += " and s.forenames LIKE UPPER('" + forenames.trim() + "')";}
				if(surname != null && !surname.equals("")) {
					// Escape apostrophes
					surname = surname.replaceAll("'", "\''");
					query += " and s.surname LIKE UPPER('" + surname.trim() + "')";}
				if(dob != null && !dob.equals("")) {
					query += " and s.dob = to_date('" + dob + "', 'DD/MM/YYYY') ";}
				if(postcode != null && !postcode.equals("") && postcode.contains("*")) {
					query += " and UPPER(sha.post_code) LIKE UPPER('" + postcode.trim() + "')";}
				if(postcode != null && !postcode.equals("") && !postcode.contains("*")) {
					query += " and UPPER(sha.post_code) = UPPER('" + postcode.trim() + "')";}
		
				if(maxresults != null && !maxresults.equals(""))
				{
					int mr;
					try
					{
						mr = Integer.parseInt(maxresults);
					}
					catch(NumberFormatException ex)
					{
						mr = 200;
					}
					if(mr > 0)
					{
						query += " and rownum <= " + mr;				
					}
				}
			}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "query", query );
		pipelineCursor_1.destroy();
			
		// --- <<IS-END>> ---

                
	}



	public static final void getTaskDetails (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getTaskDetails)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] record:0:required TaskData
		// [o] field:0:required studCrseYearID
		// [o] field:0:required taskTypeDisplayLabel
		// [o] field:0:required taskDataUserID
		// [o] field:0:required taskType
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		
			// Get the TaskData object from the pipeline
			// This contains the data to be updated	from the database
			IDataCursor allTaskDataCursor;
			IData	allTaskData = IDataUtil.getIData( pipelineCursor, "TaskData" );
			String studCrseYearID = "";
			String taskTypeDisplayLabel = "";
			String taskDataUserID = "";
			String taskType = "";
		
			if (allTaskData != null)
			{
				allTaskDataCursor = allTaskData.getCursor();		
				
				// Get the Student_Data object
				if(allTaskDataCursor.first("Student_Data"))
				{
					IData student_Data = (IData)allTaskDataCursor.getValue();
					IDataCursor student_DataCursor = student_Data.getCursor();
				
					//  Go ahead and get the stud_crse_year_id for the student
					if (student_DataCursor.first("studCrseYearId")) studCrseYearID = IDataUtil.getString(student_DataCursor, "studCrseYearId" );
				}
				// Get the Task_Data object
				if(allTaskDataCursor.first("Task_Data"))
				{
					IData task_Data = (IData)allTaskDataCursor.getValue();
					IDataCursor task_DataCursor = task_Data.getCursor();
		
					//  Go ahead and get the taskType for the task
					if (task_DataCursor.first("taskType")) taskType = IDataUtil.getString(task_DataCursor, "taskType" );
				
					//  Go ahead and get the taskTypeDisplayLabel for the task
					if (task_DataCursor.first("taskTypeDisplayLabel")) taskTypeDisplayLabel = IDataUtil.getString(task_DataCursor, "taskTypeDisplayLabel" );
		
					//  Go ahead and get the taskDataUserID for the task
					if (task_DataCursor.first("userID")) taskDataUserID = IDataUtil.getString(task_DataCursor, "userID" );
				} 
		
			}
		
		
		IDataUtil.put( pipelineCursor, "studCrseYearID", studCrseYearID );
		IDataUtil.put( pipelineCursor, "taskTypeDisplayLabel", taskTypeDisplayLabel );
		IDataUtil.put( pipelineCursor, "taskDataUserID", taskDataUserID );
		IDataUtil.put( pipelineCursor, "taskType", taskType );
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}
}

