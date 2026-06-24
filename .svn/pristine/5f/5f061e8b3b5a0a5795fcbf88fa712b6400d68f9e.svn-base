package STEPS_UI_Student.ShellLetters;

// -----( IS Java Code Template v1.2
// -----( CREATED: 17/03/2016 15:25:13 GMT
// -----( ON-HOST: saas204

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import uk.gov.saas.steps.util.TimeStamp;
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void getShellTimeStamp (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getShellTimeStamp)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required filename
		// [o] field:0:required timestamp
	IDataCursor pipelineCursor = pipeline.getCursor();
	String	filename = IDataUtil.getString( pipelineCursor, "filename" );
	pipelineCursor.destroy();

	TimeStamp ts = new TimeStamp();
	String timestamp = ts.getCreationDate(filename);

	IDataCursor pipelineCursor_1 = pipeline.getCursor();
	IDataUtil.put( pipelineCursor_1, "timestamp", timestamp );
	pipelineCursor_1.destroy();
	
		// --- <<IS-END>> ---

                
	}



	public static final void ignoreTempWordDoc (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(ignoreTempWordDoc)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] recref:1:required myfiles STEPS_UI_Student.ShellLetters.Documents:MyFile
		// [o] recref:1:required myfiles STEPS_UI_Student.ShellLetters.Documents:MyFile
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
		// myfiles
		int countValidFiles = 0;
		IData[]	myfiles_1 = null;
		
			// Check myfiles for temp word documents and count number of valid files
			IData[]	myfiles = IDataUtil.getIDataArray( pipelineCursor, "myfiles" );
			if ( myfiles != null)
			{
				for ( int i = 0; i < myfiles.length; i++ )
				{
					IDataCursor myfilesCursor = myfiles[i].getCursor();
					String	Name = IDataUtil.getString( myfilesCursor, "Name" );
					if(!Name.contains("~")) {
						countValidFiles++;
					}
					myfilesCursor.destroy();
				}
			
			myfiles_1 = new IData[countValidFiles];
			int validFilesIndex = 0;
		
			// Process list again but copy valid files to new array
			for ( int i = 0; i < myfiles.length; i++ )
			{
				IDataCursor myfilesCursor = myfiles[i].getCursor();
				String	FullName = IDataUtil.getString( myfilesCursor, "FullName" );
				String	Name = IDataUtil.getString( myfilesCursor, "Name" );
				String	Created = IDataUtil.getString( myfilesCursor, "Created" );
				if(!Name.contains("~"))
				{
					myfiles_1[validFilesIndex] = IDataFactory.create();
					IDataCursor myfiles_1Cursor = myfiles_1[validFilesIndex].getCursor();
					IDataUtil.put( myfiles_1Cursor, "FullName", FullName );
					IDataUtil.put( myfiles_1Cursor, "Name", Name );
					IDataUtil.put( myfiles_1Cursor, "Created", Created );
					validFilesIndex++;
					myfiles_1Cursor.destroy();
				}
				myfilesCursor.destroy();
			}
		}
		pipelineCursor.destroy();
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "myfiles", myfiles_1 );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}
}

