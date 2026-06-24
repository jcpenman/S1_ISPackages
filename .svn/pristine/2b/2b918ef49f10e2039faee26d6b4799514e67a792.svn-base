package STEPS_UI_Student.Task;

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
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




	public static final void deriveTaskFamily (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(deriveTaskFamily)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required taskType
		// [o] field:0:required taskFamily
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	taskType = IDataUtil.getString( pipelineCursor, "taskType" );
		pipelineCursor.destroy();
		
			if(taskType==null||taskType.equals(""))
			{
				throw new ServiceException("Exception in STEPS_UI.Tasks.Java:deriveTaskFamily. Pipeline value taskType "
				+"is null or zero length");
			}
		
		        String taskFamily = null;
			
			//If the task type name contains QA but not REWORK it is a QUALITYASSURANCE task
		        if(taskType.indexOf("QA")!=-1&&taskType.indexOf("REWORK")==-1)
		        {
		          taskFamily = "QUALITYASSURANCE";
		        }
			//Otherwise it is a CASEWORK task
		        else
		        {
		           taskFamily = "CASEWORK";         
		        }
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "taskFamily", taskFamily );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void getAdHocTaskQARoleNameAndWorkQueueJS (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getAdHocTaskQARoleNameAndWorkQueueJS)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required userID
		// [o] field:0:required adHocTaskQARoleName
		// [o] field:0:required workQueue
		//Get the userID from the pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		String	userID = IDataUtil.getString( pipelineCursor, "userID" );
		if(userID==null) userID = "";
		
		//Establish the roles the user is a member of
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryPrincipal user = ids.lookupPrincipalByName(userID, IDirectoryPrincipal.TYPE_USER);
		List<IDirectoryRole> roles = ids.getRoleMembership(user.getID());
		Iterator<IDirectoryRole> iter = roles.iterator();
		
		String adHocTaskQARoleName = "";
		String workQueue = "";
		
		//Iterate the roles and set the AdHoc Task QA Role Name appropriately if membership is found.
		//The main eight are included at the moment though more may follow for Fraud, Finance
		//Policy etc.
		while(iter.hasNext())
		{
			IDirectoryRole role = iter.next();
			if(role.getName().equalsIgnoreCase("STEPSDST1WQ"))
			{
				adHocTaskQARoleName = "STEPSDST1WQ";
				workQueue = "DST1";
				break;
			}
			if(role.getName().equalsIgnoreCase("STEPSDST2WQ"))
			{
				adHocTaskQARoleName = "STEPSDST2WQ";
				workQueue = "DST2";
				break;
			}
			if(role.getName().equalsIgnoreCase("STEPSDST3WQ"))
			{
				adHocTaskQARoleName = "STEPSDST1WQ";
				workQueue = "DST3";
				break;
			}
			if(role.getName().equalsIgnoreCase("STEPSUGWQ"))
			{
				adHocTaskQARoleName = "STEPSUGQAQ";
				workQueue = "UG";
			}
			else if(role.getName().equalsIgnoreCase("STEPSEUWQ"))
			{
				adHocTaskQARoleName = "STEPSEUQAQ";
				workQueue = "EU";
			}
			else if(role.getName().equalsIgnoreCase("STEPSDSAWQ"))
			{
				adHocTaskQARoleName = "STEPSDSAQAQ";
				workQueue = "DSA";
			}
			else if(role.getName().equalsIgnoreCase("STEPSPGWQ"))
			{
				adHocTaskQARoleName = "STEPSPGQAQ";
				workQueue = "PG";
			}
			else if(role.getName().equalsIgnoreCase("STEPSRUKWQ"))
			{
				adHocTaskQARoleName = "STEPSRUKQAQ";
				workQueue = "RUK";
			}
			else if(role.getName().equalsIgnoreCase("STEPSAHPWQ"))
			{
				adHocTaskQARoleName = "STEPSAHPQAQ";
				workQueue = "AHP";
			}
			else if(role.getName().equalsIgnoreCase("STEPSNMSBWQ"))
			{
				adHocTaskQARoleName = "STEPSNMSBQAQ";
				workQueue = "NMSB";
			}
			else if(role.getName().equalsIgnoreCase("STEPSDebtWQ"))
			{
				adHocTaskQARoleName = "STEPSDebtQAQ";
				workQueue = "Debt";
			}
			else if(role.getName().equalsIgnoreCase("STEPSGEUWQ"))
			{
				adHocTaskQARoleName = "STEPSGEUQAQ";
				workQueue = "GEU";
			}
			else if(role.getName().equalsIgnoreCase("STEPSFraudWQ"))
			{
				adHocTaskQARoleName = "STEPSFraudQAQ";
				workQueue = "Fraud";
			}
			else if(role.getName().equalsIgnoreCase("STEPSFinWQ"))
			{
				adHocTaskQARoleName = "STEPSFinQAQ";
				workQueue = "Fin";
			}
			else if(role.getName().equalsIgnoreCase("STEPSPolicyWQ"))
			{
				adHocTaskQARoleName = "STEPSPolicyQAQ";
				workQueue = "Policy";
			}
		}
		
		//If no appropriate role is found throw a ServiceException
		if(adHocTaskQARoleName.equals(""))
		{
			 throw new ServiceException("ServiceException thrown in Java Service STEPS_UI.Tasks.Java:getAdHocTaskQARoleNameJS. "+
				"The specified user could not be found in any role.");
		}
		
		//Put the AdHoc Task QA Role Name and workQueue into the pipeline
		IDataUtil.put( pipelineCursor, "adHocTaskQARoleName", adHocTaskQARoleName );
		IDataUtil.put( pipelineCursor, "workQueue", workQueue );
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void getAvailableWorkQsByUserRole (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getAvailableWorkQsByUserRole)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required userId
		// [o] field:1:required AvailableWorkQs
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	userId = IDataUtil.getString( pipelineCursor, "userId" );
		pipelineCursor.destroy();
		String[] AvailableWorkQs;
		HashSet<String> workQueues = new HashSet<String>();
		
		if(userId == null || userId.equals("")) {
			AvailableWorkQs = new String[0];
		} else {
			IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
			IDirectoryPrincipal user = ids.lookupPrincipalByName(userId, IDirectoryPrincipal.TYPE_USER);
			java.util.List<IDirectoryRole> roles = ids.getRoleMembership(user.getID());
			//Iterate the roles looking for a match
			Iterator<IDirectoryRole> roleIterator = roles.iterator();
			while(roleIterator.hasNext())
			{
				IDirectoryRole role = roleIterator.next();
				if(role.getName().contains("TLQ") || role.getName().contains("QAQ") || role.getName().contains("WQ")) {
					String s = role.getName().substring("STEPS".length());
					if(s.contains("TLQ") || s.contains("QAQ")) {
						workQueues.add(s.substring(0,(s.length()) - 3));
					} else {
						workQueues.add(s.substring(0,(s.length()) - 2));
					}
				}		
			}
			AvailableWorkQs = new String[workQueues.size()];
			int count = 0;
			Iterator<String> workQueueIterator = workQueues.iterator();
			while(workQueueIterator.hasNext()) {
				AvailableWorkQs[count] = workQueueIterator.next();
				count++;
			}
		}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		
		
		IDataUtil.put( pipelineCursor_1, "AvailableWorkQs", AvailableWorkQs );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void synchStudentTasks (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(synchStudentTasks)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] record:0:required TaskData
		// [i] recref:0:required STEPS_UI.Tasks.Docs:StudentTaskDataSynch STEPS_UI_Student.Task.Docs:StudentTaskDataSynch
		// [o] record:0:required TaskData
		//Log entering the service
		com.wm.util.JournalLogger.log(	com.wm.util.JournalLogger.INFO,
						com.wm.util.JournalLogger.FAC_FLOW_SVC,
						com.wm.util.JournalLogger.WARNING,
						"Entering STEPS_UI.Tasks.Java:synchStudentTasks");
		
		// Get the pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		
			// Get the up to date database data from the pipeline
			// StudentTaskDataSynch object contains this information
			IData	StudentTaskDataSynch = IDataUtil.getIData( pipelineCursor, "STEPS_UI.Tasks.Docs:StudentTaskDataSynch" );
			
			String	studRefNum = null;
			String	forenames = null;
			String	surname = null;
			String	dob = null;
			String	slc_ref_no = null;
			String	postCode = null;
			String	nino = null;
			String	instCode = null;
			String	instName = null;
			String	crseCode = null;
			String	crseName = null;
		
			if ( StudentTaskDataSynch != null)
			{
				com.wm.util.JournalLogger.log(	com.wm.util.JournalLogger.INFO,
						com.wm.util.JournalLogger.FAC_FLOW_SVC,
						com.wm.util.JournalLogger.WARNING,
						"StudentTaskDataSynch Document found");
				IDataCursor StudentTaskDataSynchCursor = StudentTaskDataSynch.getCursor();
				studRefNum = IDataUtil.getString( StudentTaskDataSynchCursor, "stud_ref_num" );
				forenames = IDataUtil.getString( StudentTaskDataSynchCursor, "forenames" );
				surname = IDataUtil.getString( StudentTaskDataSynchCursor, "surname" );
				dob = IDataUtil.getString( StudentTaskDataSynchCursor, "dob" );
				slc_ref_no = IDataUtil.getString( StudentTaskDataSynchCursor, "slc_reference" );
				postCode = IDataUtil.getString( StudentTaskDataSynchCursor, "postcode" );
				nino = IDataUtil.getString( StudentTaskDataSynchCursor, "nino" );
				instCode = IDataUtil.getString( StudentTaskDataSynchCursor, "inst_code" );
				instName = IDataUtil.getString( StudentTaskDataSynchCursor, "inst_name" );
				crseCode = IDataUtil.getString( StudentTaskDataSynchCursor, "crse_code" );
				crseName = IDataUtil.getString( StudentTaskDataSynchCursor, "crse_name" );
				com.wm.util.JournalLogger.log(	com.wm.util.JournalLogger.INFO,
						com.wm.util.JournalLogger.FAC_FLOW_SVC,
						com.wm.util.JournalLogger.WARNING,
						"Student Reference Number is " + studRefNum);
				StudentTaskDataSynchCursor.destroy();
			}
		
			// Get the TaskData object from the pipeline
			// This contains the data to be updated	from the database
			IDataCursor allTaskDataCursor;
			IData	allTaskData = IDataUtil.getIData( pipelineCursor, "TaskData" );
		
			if (allTaskData != null)
			{
				allTaskDataCursor = allTaskData.getCursor();		
				
				// Get the Student_Data object
				if(allTaskDataCursor.first("Student_Data"))
				{
					IData student_Data = (IData)allTaskDataCursor.getValue();
					IDataCursor student_DataCursor = student_Data.getCursor();
				
					//  Go ahead and update the Student_Data document with database data
					if (student_DataCursor.first("forenames")&&forenames!=null) student_DataCursor.setValue(forenames.toUpperCase());
					if (student_DataCursor.first("surname")&&surname!=null) student_DataCursor.setValue(surname.toUpperCase());
					if (student_DataCursor.first("dob")&&dob!=null) student_DataCursor.setValue(dob.toUpperCase());
					if (student_DataCursor.first("slc_ref_no")&&slc_ref_no!=null) student_DataCursor.setValue(slc_ref_no.toUpperCase());
					if (student_DataCursor.first("postCode")&&postCode!=null) student_DataCursor.setValue(postCode.toUpperCase());
					if (student_DataCursor.first("nino")&&nino!=null) student_DataCursor.setValue(nino.toUpperCase());
					if (student_DataCursor.first("instCode")&&instCode!=null) student_DataCursor.setValue(instCode.toUpperCase());
					if (student_DataCursor.first("instName")&&instName!=null) student_DataCursor.setValue(instName.toUpperCase());
					if (student_DataCursor.first("crseCode")&&crseCode!=null) student_DataCursor.setValue(crseCode.toUpperCase());
					if (student_DataCursor.first("crseName")&&crseName!=null) student_DataCursor.setValue(crseName.toUpperCase());
					com.wm.util.JournalLogger.log(	com.wm.util.JournalLogger.INFO,
						com.wm.util.JournalLogger.FAC_FLOW_SVC,
						com.wm.util.JournalLogger.WARNING,
						"Pipeline data updated");
				}
			}
		
		// Put the TaskData document back in the pipeline
		IDataUtil.put( pipelineCursor, "TaskData", allTaskData );
		pipelineCursor.destroy();
		//Log exiting the service
		com.wm.util.JournalLogger.log(	com.wm.util.JournalLogger.INFO,
						com.wm.util.JournalLogger.FAC_FLOW_SVC,
						com.wm.util.JournalLogger.WARNING,
						"Exiting STEPS_UI.Tasks.Java:synchStudentTasks");
		// --- <<IS-END>> ---

                
	}
}

