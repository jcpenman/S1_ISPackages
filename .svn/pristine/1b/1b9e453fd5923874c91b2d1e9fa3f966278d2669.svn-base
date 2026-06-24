package STEPS_UI_Student.Benefactor;

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.net.*;
import java.io.*;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void createSearchQuery (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(createSearchQuery)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required nino
		// [i] field:0:required forenames
		// [i] field:0:required surname
		// [i] field:0:required postcode
		// [i] field:0:required ben_id_1
		// [i] field:0:required ben_id_2
		// [o] field:0:required query
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	nino = IDataUtil.getString( pipelineCursor, "nino" );
			String	forenames = IDataUtil.getString( pipelineCursor, "forenames" );
			String	surname = IDataUtil.getString( pipelineCursor, "surname" );
			String	postcode = IDataUtil.getString( pipelineCursor, "postcode" );
			String	ben_id_1 = IDataUtil.getString( pipelineCursor, "ben_id_1" );
			String	ben_id_2 = IDataUtil.getString( pipelineCursor, "ben_id_2" );
		pipelineCursor.destroy();
		
			String query =  "select b.ben_id, b.title, b.ben_ni_no, b.initials, b.forenames, b.surname, " +
					" b.house_no_name, b.addr_l1, b.addr_l2, b.addr_l3, b.addr_l4, " +
					" b.post_code, b.tele_no, b.email_addr from benefactor b where (1=1) ";
					
			if(	(nino == null || nino.equals("")) &&
				(forenames == null || forenames.equals("")) &&
				(surname == null || surname.equals("")) &&
				(postcode == null || postcode.equals("")) ) {
				query = null;
			} else {
				if(nino != null && !nino.equals("")) {
					query += " and UPPER(b.ben_ni_no) LIKE UPPER('" + nino + "')";}
				if(forenames != null && !forenames.equals("")) {
					query += " and UPPER(b.forenames) LIKE UPPER('" + forenames + "')";}
				if(surname != null && !surname.equals("")) {
					query += " and UPPER(b.surname) LIKE UPPER('" + surname + "')";}
				if(postcode != null && !postcode.equals("")) {
					query += " and UPPER(b.post_code) LIKE UPPER('" + postcode + "')";}
				if(ben_id_1 != null && !ben_id_1.equals("")) {
					query += " and b.ben_id != '" + ben_id_1 + "'";}
				if(ben_id_2 != null && !ben_id_2.equals("")) {
					query += " and b.ben_id != '" + ben_id_2 + "'";}
				}
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "query", query );
		pipelineCursor_1.destroy();
			
		// --- <<IS-END>> ---

                
	}
}

