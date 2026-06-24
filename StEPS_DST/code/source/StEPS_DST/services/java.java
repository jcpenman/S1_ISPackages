package StEPS_DST.services;

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.wm.util.JournalLogger;
// --- <<IS-END-IMPORTS>> ---

public final class java

{
	// ---( internal utility methods )---

	final static java _instance = new java();

	static java _newInstance() { return new java(); }

	static java _cast(Object o) { return (java)o; }

	// ---( server methods )---




	public static final void getStudentTaskData (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getStudentTaskData)>> ---
		// @sigtype java 3.5
		// [o] recref:0:required studentTaskData StEPS_DST.documents:studentTaskData
		// [o] object:0:required dateOfBirth
		//com.wm.util.JournalLogger.log(JournalLogger.INFO, JournalLogger.FAC_FLOW_SVC, JournalLogger.WARNING, "STARTED");
		
		IDataCursor pipelineCursor = pipeline.getCursor();
		
		String taskID = null;
		String taskName = null;
		String status = null;
		String[] assignedToList = null; //JCP270520 to fix defect 15
		String crseName = null;
		String crseCode = null;
		String instName = null;
		String instCode = null;
		String sessionCode = null;
		String studRefNum = null;
		String dob = null;
		Date dateOfBirth = null;
		
		String category = null;
		String workQueue = null;
		String taskType = null;
		String taskTypeName = null;
		String createdDate = null;
		String processModelID = null;
		
		// pipeline
		//get the Task list
		
		IData[] id1 = IDataUtil.getIDataArray( pipelineCursor, "Tasks" );
		if ( id1 != null )
		{
		
			  //Get the first task document (will only be one as the query is uses the process id)
			  IDataCursor ic1 = id1[0].getCursor();
			  taskID = IDataUtil.getString(ic1, "TaskID");
			  
		
		      if(ic1 != null)
			  {
				  IData id2 = IDataUtil.getIData(ic1, "TaskData");
				  if(id2 != null)
				  {
					  IData taskInfo = IDataUtil.getIData(ic1, "TaskInfo");
		
					  if(taskInfo != null) {
						  IDataCursor taskInfoCursor = taskInfo.getCursor();
						  taskName = IDataUtil.getString(taskInfoCursor, "name");
						  status = IDataUtil.getString(taskInfoCursor, "status");
						  //JCP270520 assignedToList = IDataUtil.getString(taskInfoCursor, "assignedToList");
						  assignedToList = IDataUtil.getStringArray(taskInfoCursor, "assignedToList");
						  //com.wm.util.JournalLogger.log(JournalLogger.INFO, JournalLogger.FAC_FLOW_SVC, JournalLogger.WARNING, "Assigned to " + assignedToList[0]);
						  createdDate  = IDataUtil.getString(taskInfoCursor, "createdDate");
						  processModelID = IDataUtil.getString(taskInfoCursor, "processModelID");
						  //com.wm.util.JournalLogger.log(JournalLogger.INFO, JournalLogger.FAC_FLOW_SVC, JournalLogger.WARNING, "Process Model ID " + processModelID);
						  
					  }
					  IDataCursor ic2 = id2.getCursor();
		  			  if(ic2 != null)
					  {
		  				  
				  		IData id3 = IDataUtil.getIData(ic2,"Student_Data"); //
				  		if(id3 != null)
				  		{
				  			
				  			IDataCursor ic3 = id3.getCursor();
				  			if(ic3 != null)
				  			{
				  				String nino = IDataUtil.getString(ic3, "nino");
				  				crseName = IDataUtil.getString(ic3, "crseName");
				  				crseCode = IDataUtil.getString(ic3, "crseCode");
				  				instName = IDataUtil.getString(ic3, "instName");
				  				instCode = IDataUtil.getString(ic3, "instCode");
				  				
				  				
				  				dob      = IDataUtil.getString(ic3, "dob");
		
				  		        
				  			  
		
				  			  dateOfBirth = null;
				  			  if(dob!=null){
				  			try {
				  				//com.wm.util.JournalLogger.log(JournalLogger.INFO, JournalLogger.FAC_FLOW_SVC, JournalLogger.WARNING, "Date of Birth before conversion " + dob);
				  				dateOfBirth = new SimpleDateFormat("dd/MM/yyyy").parse(dob);
				  				//com.wm.util.JournalLogger.log(JournalLogger.INFO, JournalLogger.FAC_FLOW_SVC, JournalLogger.WARNING, "Date of Birth " + dateOfBirth);
				  			} catch (ParseException e) {
				  				// TODO Auto-generated catch block
				  				e.printStackTrace();
				  			}
				  			  }
		
				  				
				  				studRefNum = IDataUtil.getString(ic3, "studRefNum");
				  				sessionCode = IDataUtil.getString(ic3, "sessionCode");
							}
				  			// get Task Data
			  				IData task_data =  IDataUtil.getIData(ic2, "Task_Data");
			  				IDataCursor task_DataCursor = task_data.getCursor();
			  				if(task_data != null) {
			  					category = IDataUtil.getString(task_DataCursor, "category");
			  					workQueue = IDataUtil.getString(task_DataCursor, "workQueue");
			  					taskType = IDataUtil.getString(task_DataCursor, "taskType");
			  					taskTypeName = IDataUtil.getString(task_DataCursor, "taskTypeDisplayLabel");
			  					
			  				}
							
						}
					}
		  		}
			}
		 }
		IDataUtil.put(pipelineCursor,  "taskID",  taskID);
		IDataUtil.put(pipelineCursor,  "taskName",  taskName);
		
		
		
		IDataUtil.put(pipelineCursor,  "crseName",  crseName);
		IDataUtil.put(pipelineCursor,  "crseCode",  crseCode);
		IDataUtil.put(pipelineCursor,  "instName",  instName);
		IDataUtil.put(pipelineCursor,  "instCode",  instCode);
		IDataUtil.put(pipelineCursor,  "dob",  dob);
		
		IDataUtil.put(pipelineCursor,  "category",  category);
		IDataUtil.put(pipelineCursor,  "workQueue", workQueue);
		IDataUtil.put(pipelineCursor,  "taskType",  taskType);
		IDataUtil.put(pipelineCursor,  "taskTypeName",  taskTypeName);
		IDataUtil.put(pipelineCursor,  "createdDate",  createdDate);
				
		
		
		IData	studentTaskData = IDataFactory.create();
		IDataCursor studtaskDataCursor = studentTaskData.getCursor();
		IDataUtil.put( studtaskDataCursor, "APPLICATION_STATUS", "APPLICATION_STATUS" );
		IDataUtil.put( studtaskDataCursor, "CARE_EXPERIENCED", "CARE_EXPERIENCED" );
		IDataUtil.put( studtaskDataCursor, "CESB", "CESB" );
		IDataUtil.put( studtaskDataCursor, "COMPLEX_RES", "COMPLEX_RES" );
		IDataUtil.put( studtaskDataCursor, "CRSE_NAME", crseName );
		//com.wm.util.JournalLogger.log(JournalLogger.INFO, JournalLogger.FAC_FLOW_SVC, JournalLogger.WARNING, "Course Name " + crseName);
		IDataUtil.put( studtaskDataCursor, "CRSE_CODE", crseCode );
		IDataUtil.put( studtaskDataCursor, "CRSE_YEAR", "CRSE_YEAR" );
		IDataUtil.put( studtaskDataCursor, "DATE_APPL_RECVD", "DATE_APPL_RECVD" );
		IDataUtil.put( studtaskDataCursor, "DEPENDANTS_ALLOWANCE", "DEPENDANTS_ALLOWANCE" );
		IDataUtil.put( studtaskDataCursor, "DOB", dob );
		IDataUtil.put( studtaskDataCursor, "ESTRANGED", "ESTRANGED" );
		IDataUtil.put( studtaskDataCursor, "INDEPENDENT", "INDEPENDENT" );
		IDataUtil.put( studtaskDataCursor, "INST_CODE", instCode );
		IDataUtil.put( studtaskDataCursor, "INST_NAME", instName );
		IDataUtil.put( studtaskDataCursor, "LPA", "LPA" );
		IDataUtil.put( studtaskDataCursor, "LPG", "LPG" );
		IDataUtil.put( studtaskDataCursor, "OTHER_AWARD", "OTHER_AWARD" );
		IDataUtil.put( studtaskDataCursor, "SNB", "SNB" );
		IDataUtil.put( studtaskDataCursor, "SNIE", "SNIE" );
		IDataUtil.put( studtaskDataCursor, "SNMB_CHILDCARE", "SNMB_CHILDCARE" );
		IDataUtil.put( studtaskDataCursor, "STUDENT_LOAN", "STUDENT_LOAN" );
		IDataUtil.put( studtaskDataCursor, "STUD_POST_LOAN16", "STUD_POST_LOAN16" );
		IDataUtil.put( studtaskDataCursor, "STUD_REF_NO", studRefNum );
		IDataUtil.put( studtaskDataCursor, "TASK_CREATED", createdDate );
		IDataUtil.put( studtaskDataCursor, "TASK_ID", taskID );
		IDataUtil.put( studtaskDataCursor, "TFEL", "TFEL" );
		IDataUtil.put( studtaskDataCursor, "TUITION_FEE", "TUITION_FEE" );
		IDataUtil.put( studtaskDataCursor, "UG_DEP_GRANT", "UG_DEP_GRANT" );
		IDataUtil.put( studtaskDataCursor, "UG_DSA_GRANT", "UG_DSA_GRANT" );
		IDataUtil.put( studtaskDataCursor, "CATEGORY", category );
		IDataUtil.put( studtaskDataCursor, "TASK_TYPE", taskTypeName ); //JCP270520 part of fix to defect 15
		IDataUtil.put( studtaskDataCursor, "TASK_NAME", taskName );
		IDataUtil.put( studtaskDataCursor, "WORK_QUEUE", workQueue );
		IDataUtil.put( studtaskDataCursor, "YSB", "YSB" );
		IDataUtil.put( studtaskDataCursor, "SESSION_CODE", sessionCode);
		//com.wm.util.JournalLogger.log(JournalLogger.INFO, JournalLogger.FAC_FLOW_SVC, JournalLogger.WARNING, "DEBUG - SESSION CODE " + sessionCode);
		//JCP270520 fix to defect 15
		String assignedTo = taskTypeName + "(" + assignedToList[0] + ")";
		IDataUtil.put( studtaskDataCursor, "TASK_DETAILS", assignedTo);
		
		//JCP270520IDataUtil.put( studtaskDataCursor, "TASK_DETAILS", processModelID);
		
		
		IDataUtil.put( pipelineCursor, "studentTaskData", studentTaskData );
		
		studtaskDataCursor.destroy();
		IDataUtil.put( pipelineCursor, "dateOfBirth", dateOfBirth );
		
		
		pipelineCursor.destroy();
		
		
			
		// --- <<IS-END>> ---

                
	}
}

