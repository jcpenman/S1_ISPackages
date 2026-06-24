package StEPS_Common.documents;

// -----( IS Java Code Template v1.2
// -----( CREATED: 03/11/2009 11:49:33 GMT
// -----( ON-HOST: gv37eda

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import com.webmethods.sc.directory.*;
import java.util.*;
// --- <<IS-END-IMPORTS>> ---

public final class StudentApplication

{
	// ---( internal utility methods )---

	final static StudentApplication _instance = new StudentApplication();

	static StudentApplication _newInstance() { return new StudentApplication(); }

	static StudentApplication _cast(Object o) { return (StudentApplication)o; }

	// ---( server methods )---




	public static final void getAdHocTaskQARoleNameJS (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getAdHocTaskQARoleNameJS)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required userID
		// [o] field:0:required adHocTaskQARoleName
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
		
		//Iterate the roles and set the AdHoc Task QA Role Name appropriately if membership is found.
		//The main four are included at the moment though more will probably follow for Fraud, Finance
		//Policy etc.
		while(iter.hasNext())
		{
			IDirectoryRole role = iter.next();
			if(role.getName().equalsIgnoreCase("STEPSUGWQ"))
			{
				adHocTaskQARoleName = "STEPSUGQAQ";
			}
			else if(role.getName().equalsIgnoreCase("STEPSEUWQ"))
			{
				adHocTaskQARoleName = "STEPSEUQAQ";
			}
			else if(role.getName().equalsIgnoreCase("STEPSDSAPGWQ"))
			{
				adHocTaskQARoleName = "STEPSDSAPGQAQ";
			}
			else if(role.getName().equalsIgnoreCase("STEPSRUKAHPWQ"))
			{
				adHocTaskQARoleName = "STEPSRUKAHPWQAQ";
			}
		}
		
		//If no appropriate role is found throw a ServiceException
		if(adHocTaskQARoleName.equals(""))
		{
			 throw new ServiceException("ServiceException thrown in Java Service STEPS_UI.Tasks.Java:getAdHocTaskQARoleNameJS. "+
				"The specified user could not be found in any role.");
		}
		
		//Put the AdHoc Task QA Role Name into the pipeline
		IDataUtil.put( pipelineCursor, "adHocTaskQARoleName", adHocTaskQARoleName );
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}
}

