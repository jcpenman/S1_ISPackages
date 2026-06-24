package STEPS_UI_Student.Instalments;

// -----( IS Java Code Template v1.2
// -----( CREATED: 26/04/2016 11:50:51 BST
// -----( ON-HOST: saas93

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.util.*;
import uk.gov.saas.steps.pdfLetter.*;
import java.io.*;
import org.krysalis.barcode4j.*;
import java.awt.image.*;
import java.text.SimpleDateFormat;
import com.klg.jclass.page.*;
// --- <<IS-END-IMPORTS>> ---

public final class Java

{
	// ---( internal utility methods )---

	final static Java _instance = new Java();

	static Java _newInstance() { return new Java(); }

	static Java _cast(Object o) { return (Java)o; }

	// ---( server methods )---




	public static final void buildReport (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(buildReport)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] recref:0:required header STEPS_UI_Student.Instalments.Documents:award_report_header
		// [i] recref:1:required Awards STEPS_UI_Student.Instalments.Documents:award_report_assessed_awards
		// [i] field:0:required file_name
		// [i] field:0:required pdfDir
		// [i] field:0:required templateDir
		// [o] field:0:required error_boolean
		// [o] field:0:required error_text
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			
			// define error variables
			String 	error_boolean = "false";
			String 	error_text = "";				
			
			try {
			
				/***************** Get input data ***********************/
				IData	header = IDataUtil.getIData( pipelineCursor, "header" );
				IData[]	Awards = IDataUtil.getIDataArray( pipelineCursor, "Awards" );			
				String	file_name = IDataUtil.getString( pipelineCursor, "file_name" );
				String	pdfDir = IDataUtil.getString( pipelineCursor, "pdfDir" );
				String	templateDir = IDataUtil.getString( pipelineCursor, "templateDir" );
		
				if ( header == null) // If header info is null throw exception
				{
					throw new Exception("No header data has been passed");
				}
							
				IDataCursor headerCursor = header.getCursor(); // Extract header information
				String	date_out = IDataUtil.getString( headerCursor, "date_out" );
				String	session_out = IDataUtil.getString( headerCursor, "session_out" );
				String	student_out = IDataUtil.getString( headerCursor, "student_out" );
				String	name_out = IDataUtil.getString( headerCursor, "name_out" );
				String	inst_code_out = IDataUtil.getString( headerCursor, "inst_code_out" );
				String	inst_name_out = IDataUtil.getString( headerCursor, "inst_name_out" );
				String	course_code_out = IDataUtil.getString( headerCursor, "course_code_out" );
				String	course_name_out = IDataUtil.getString( headerCursor, "course_name_out" );
				String	course_year_out = IDataUtil.getString( headerCursor, "course_year_out" );
				String	scheme_out = IDataUtil.getString( headerCursor, "scheme_out" );
				String	student_type_out = IDataUtil.getString( headerCursor, "student_type_out" );
				String	loan_given_out = IDataUtil.getString( headerCursor, "loan_given_out" );
				String	fee_loan_given_out = IDataUtil.getString( headerCursor, "fee_loan_given_out" );
				String	max_loan_requested_out = IDataUtil.getString( headerCursor, "max_loan_requested_out" );
				String	loan_request_out = IDataUtil.getString( headerCursor, "loan_request_out" );
				String	max_fee_loan_requested_out = IDataUtil.getString( headerCursor, "max_fee_loan_requested_out" );
				String	fee_loan_request_amount_out = IDataUtil.getString( headerCursor, "fee_loan_request_amount_out" );
				String	student_contribution_out = IDataUtil.getString( headerCursor, "student_contribution_out" );
				String	parental_contribution_out = IDataUtil.getString( headerCursor, "parental_contribution_out" );
				String	spouse_contribution_out = IDataUtil.getString( headerCursor, "spouse_contribution_out" );
				String	total_used_contribution_out = IDataUtil.getString( headerCursor, "total_used_contribution_out" );
				String	residual_contribution_out = IDataUtil.getString( headerCursor, "residual_contribution_out" );
				String	fee_entitlement_out = IDataUtil.getString( headerCursor, "fee_entitlement_out" );
				String	fee_type_out = IDataUtil.getString( headerCursor, "fee_type_out" );
				String	total_student_debt_out = IDataUtil.getString( headerCursor, "total_student_debt_out" );
				String	active_student_debt_out = IDataUtil.getString( headerCursor, "active_student_debt_out" );
				String	deferred_student_debt_out = IDataUtil.getString( headerCursor, "deferred_student_debt_out" );
				String	total_nmsb_debt_out = IDataUtil.getString( headerCursor, "total_nmsb_debt_out" );
				String	active_nmsb_debt_out = IDataUtil.getString( headerCursor, "active_nmsb_debt_out" );
				String	deferred_nmsb_debt_out = IDataUtil.getString( headerCursor, "deferred_nmsb_debt_out" );
				headerCursor.destroy();						
				
				/**************************** Define variables *********************/
				IData[]	assessed_instalments = null;
				String	award_descript = ""; // variable holds instalment name type  for instalment tables
				boolean createInstalmentHeader = true;
				final int INSTALMENTS_TABLES_LAYOUT = 3; // Defines the layout of all instalment tables. 3 = Row HEADER separated from the rest of the table with a thick line and all other rows separated by thin lines. 
				final int OTHER_TABLES_LAYOUT = 0; // All other tables on this report. 0 = no lines or headers. Font and position of text are defined by paragraph styles. 
				
				/************************** Define table headers ********************/		
				final String TABLEHEADER = " Contributions:                                                   Student Debt:                                                   NMSB Debt:"; // Used as a header for the table showing contrbutions and debt 		
				
				/********* Define paragraph styles used in the document ****************/
				ParagraphStyles Style = new ParagraphStyles(12, "Helvetica", "LEFT", 0.0, 0.0, 0.0, "BLACK");
				ParagraphStyles dateStyle = new ParagraphStyles(12, "Helvetica Bold", "RIGHT", 0.0, 0.0, 0.0, "BLACK");
				ParagraphStyles boldHeaderStyle = new ParagraphStyles(12, "Helvetica Bold", "LEFT", 0.0, 0.1, 0.1, "BLACK");
				ParagraphStyles instalHeaderStyle = new ParagraphStyles(14, "Helvetica Bold", "CENTER", 0.0, 0.0, 0.0, "BLACK");
		
				/************* Create date variables.for PDF document  ****************/
				Calendar  calendar = Calendar.getInstance();
				SimpleDateFormat  dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");	
				String todaysDate = "Date: ";
				todaysDate = todaysDate + dateFormat.format(calendar.getTime());     	
		
				/******************* Set up PDF document. **************************/
				PDFDocument pdf = new PDFDocument(pdfDir + "/" + file_name);  
				pdf.setTemplateLocation(templateDir + "/BasicDocument.xml");  //  BasicDocument.xml
				pdf.setHeader("Award Report", false); 
				pdf.createLineInHeader(13, 0, 0.45, 0.02);		
				pdf.createText(todaysDate, dateStyle, true, true);
		
				/******* Sets up table one using header information *********************/
				double[] tableOneWidths = {1.0, 4.0}; // Defines column widths in table. Used throughout code.
				ArrayList<String[]> tableOneList = new ArrayList<String[]>(); // ArrayList holds string array data to be added to table	
		
				String[] tabOneRowOne = {"Session:", session_out}; // Creates a string array
				tableOneList.add(tabOneRowOne); // Adds a string array to the list
				String[] tabOneRowTwo = {student_out, name_out};  
				tableOneList.add(tabOneRowTwo);	       
				String[] tabOneRowThree = {inst_code_out, inst_name_out};
				tableOneList.add(tabOneRowThree);
				String[] tabOneRowFour = {course_code_out, course_name_out};
				tableOneList.add(tabOneRowFour);	       	        	        	       		
				
				pdf.createTable(tableOneList, tableOneWidths, Style, OTHER_TABLES_LAYOUT); // Once array list is complete creates a table in the PDF document			
				
				/******* Sets up table Two using header information *********************/
				double[] tableTwoWidths = {1.5, 0.2, 1.0, 2.0, 1.7, 1.0}; // Defines column widths in table. Used throughout code.
				ArrayList<String[]> tableTwoList = new ArrayList<String[]>();		
		
				String[] tabTwo = {"Course Year:", course_year_out,"Scheme:", scheme_out, "Student Type:", student_type_out};
				tableTwoList.add(tabTwo);
				
				pdf.createTable(tableTwoList, tableTwoWidths, Style, OTHER_TABLES_LAYOUT);		
				
				/******* Sets up table Three using header information *********************/
				double[] tableThreeWidths = {1.5, 4.0}; // Defines column widths in table. Used throughout code.
				ArrayList<String[]> tableThreeList = new ArrayList<String[]>();	 
		
				String[] tabThreeRowOne = {"Loan Given:", loan_given_out};
				tableThreeList.add(tabThreeRowOne);
				String[] tabThreeRowTwo = {"Fee Loan Given:", fee_loan_given_out};
				tableThreeList.add(tabThreeRowTwo);	       
				
				pdf.createTable(tableThreeList, tableThreeWidths, Style, OTHER_TABLES_LAYOUT);
				
				/******* Sets up table Four using header information *********************/
				double[] tableFourWidths = {2.2, 1.0, 2.0, 1.0}; // Defines column widths in table. Used throughout code.
				ArrayList<String[]> tableFourList = new ArrayList<String[]>();	
		
				String[] tabFourRowOne = {"Max Loan Requested: ", max_loan_requested_out, "Loan Requested: ", loan_request_out};
				tableFourList.add(tabFourRowOne);
				String[] tabFourRowTwo = {"Max Fee Loan Requested: ", max_fee_loan_requested_out, "Fee Loan requested: ", fee_loan_request_amount_out};
				tableFourList.add(tabFourRowTwo);	       			
				String[] tabFourRowThree = {"Fee Entitlement: ", fee_entitlement_out, "Fee Type: ", fee_type_out};
				tableFourList.add(tabFourRowThree);	       					
				
				pdf.createTable(tableFourList, tableFourWidths, Style, OTHER_TABLES_LAYOUT);			
				
				/******* Sets up table Five using awards information *********************/
				double[] tableFiveWidths = {2.0, 0.5}; // Defines column widths in table. Used throughout code.
				ArrayList<String[]> tableFiveList = new ArrayList<String[]>();		
				
				if ( Awards != null)
				{	
					// tbl5.tableFiveRow		
					IData[] tableFiveRow = new IData[Awards.length];
					String awardType = "";
					
					for ( int i = 0; i < Awards.length; i++ )
					{	
						IDataCursor AwardsCursor = Awards[i].getCursor();	
						awardType = IDataUtil.getString( AwardsCursor, "stud_award_type" );
						
						if (!awardType.equals("FEES")) {	
							String awardTypeDesc = IDataUtil.getString( AwardsCursor, "net_amount" );
							String[] tabFiveRowOne = {awardType, awardTypeDesc};
							tableFiveList.add(tabFiveRowOne);																		
						}
						
						AwardsCursor.destroy();	
					}
					pdf.createTable(tableFiveList, tableFiveWidths, Style, OTHER_TABLES_LAYOUT);
				} 		
				
				/******* Sets up table Six using header information *********************/				
				pdf.createText(TABLEHEADER, boldHeaderStyle, false, false);	// Set up table six. Create table header first			
				
				double[] tableSixWidths = {2.5, 1.0, 2.5, 1.0, 2.5, 1.0};
				ArrayList<String[]> tableSixList = new ArrayList<String[]>();		
			
				String[] tabSixRowOne = {"Student Contribution: ", student_contribution_out, "Total: ", total_student_debt_out, "Total: ", total_nmsb_debt_out};
				tableSixList.add(tabSixRowOne);	       			
				String[] tabSixRowTwo = {"Parental Contribution: ", parental_contribution_out, "Active: ", active_student_debt_out, "Active: ", active_nmsb_debt_out};
				tableSixList.add(tabSixRowTwo);	       				
				String[] tabSixRowThree = {"Spouse Contribution: ", spouse_contribution_out, "Deferred: ", deferred_student_debt_out, "Deferred: ", deferred_nmsb_debt_out};
				tableSixList.add(tabSixRowThree);			
				
				pdf.createTable(tableSixList, tableSixWidths, Style, OTHER_TABLES_LAYOUT);
				
				/******* Sets up table Seven using header information *********************/	
				double[] tableSevenWidths = {2.0, 1.0};
				ArrayList<String[]> tableSevenList = new ArrayList<String[]>();	
		
				String[] tabSevenRowOne = {"Total Used Contribution: ", total_used_contribution_out};
				tableSevenList.add(tabSevenRowOne);
				String[] tabSevenRowTwo = {"Residual Contribution: ", residual_contribution_out};
				tableSevenList.add(tabSevenRowTwo);	      		
		
				pdf.createTable(tableSevenList, tableSevenWidths, Style, OTHER_TABLES_LAYOUT);		
				
		                /************ If awards have any instalments then create tables **********/			
		                if ( Awards != null){	                           
		                            for ( int j = 0; j < Awards.length; j++ ){
		
		                                    IDataCursor AwardsCursor = Awards[j].getCursor();
		                                    String awardType = IDataUtil.getString( AwardsCursor, "stud_award_type" );
		
		                                    award_descript = IDataUtil.getString( AwardsCursor, "award_type_descript" );																
		                                    assessed_instalments = IDataUtil.getIDataArray( AwardsCursor, "assessed_instalments" );
		
		                                    if ( assessed_instalments != null && assessed_instalments.length > 0) {
		
		                                            if (createInstalmentHeader ) {
		                                                pdf.createText("Award Instalments", instalHeaderStyle, true, true); 
		                                                createInstalmentHeader = false;
		                                            }	
		                                            pdf.createText(award_descript, boldHeaderStyle, true, true); 	
		                                      
		                                            if (awardType.equalsIgnoreCase("ADHOC")){	
		                                                    String[] tableHeader = {"Due Date", "Adhoc Type", "Amount", "Contribution", "Debt Recov'd", "Unclaimed", "Net Amount", "Overpaid", "Addr", "Payment Status", "Paid Date", "Returned" };   // Define header for instalment tables	Added ahHoc type					
		                                                    double[] tutFeeWidths = {1.3, 0.8, 1.1, 1.4, 0.8, 1.2, 1.1, 1, 1, 0.8, 1.3, 1}; // Added extra column	
		                                                    pdf.createTable(createArrayList(assessed_instalments, tableHeader, awardType), tutFeeWidths, Style, INSTALMENTS_TABLES_LAYOUT);					
		                                            } else {
		                                                    String[] tableHeader = {"Due Date", "Amount", "Contribution", "Debt Recov'd", "Unclaimed", "Net Amount", "Overpaid", "Addr", "Payment Status", "Paid Date", "Returned" };   // Define header for instalment tables	Added ahHoc type					
		                                                    double[] tutFeeWidths = {1.3, 1.1, 1.4, 0.8, 1.2, 1.1, 1, 1, 0.8, 1.3, 1}; 
		                                                    pdf.createTable(createArrayList(assessed_instalments, tableHeader, awardType), tutFeeWidths, Style, INSTALMENTS_TABLES_LAYOUT);					
		                                            }					                                                                   
		                                      }
		                            }						
		                }
		
				/**** Once all tables have been added to the PDF document generate report ****/	
				pdf.enableAddress(false);
				pdf.enableFooter(false);
				pdf.generate();				
				
			} catch (Exception e) {
				error_boolean = "true";
				error_text = e.getMessage();	
			}
			
		// pipeline
		IDataUtil.put( pipelineCursor, "error_boolean", error_boolean );
		IDataUtil.put( pipelineCursor, "error_text", error_text );
		pipelineCursor.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void convertNullOrEmptyStringToNo (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(convertNullOrEmptyStringToNo)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] object:0:required input
		// [o] field:0:required output
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Object	input = IDataUtil.get( pipelineCursor, "input" );
		pipelineCursor.destroy();
		
		String output = null;
		
		if(input != null) {	
			if(input.toString().trim().equals("") || input.toString().equals(null) ) {
				output = "No";
			} else {
				output = input.toString();
			}	
		} else {
			output = "No";
		}
		
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "output", output );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}



	public static final void getTotalContribution (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getTotalContribution)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required STUD_CONT
		// [i] field:0:required PARENT_CONT
		// [i] field:0:required SPOUSE_CONT
		// [o] field:0:required TOTAL_CONT
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			Double	STUD_CONT = Double.parseDouble(IDataUtil.getString( pipelineCursor, "STUD_CONT" ));
			Double	PARENT_CONT = Double.parseDouble(IDataUtil.getString( pipelineCursor, "PARENT_CONT" ));
			Double	SPOUSE_CONT = Double.parseDouble(IDataUtil.getString( pipelineCursor, "SPOUSE_CONT" ));
		pipelineCursor.destroy();
		
		Double TOTAL_CONT_DOUBLE = STUD_CONT + PARENT_CONT + SPOUSE_CONT;
		
		String TOTAL_CONT = Double.toString(TOTAL_CONT_DOUBLE);
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "TOTAL_CONT", TOTAL_CONT );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}

	// --- <<IS-START-SHARED>> ---
	public static ArrayList<String[]> createArrayList(IData[] assessed_instalments, String[] header, String award_type) throws Exception{
		
		/* Creates an arrayList of table rows and columns. Used by buildReport to create a list of award instalments */
		try {
		
			ArrayList<String[]> tableList = new ArrayList<String[]>();																					
			tableList.add(header);							
			
			if (award_type.equalsIgnoreCase("ADHOC")) {
				for ( int k = 0; k < assessed_instalments.length; k++ )
				{
					IDataCursor assessed_instalmentsCursor = assessed_instalments[k].getCursor();
										
					String[] tableOneRow = {
					   IDataUtil.getString( assessed_instalmentsCursor, "payment_due_date" ), 			
					   IDataUtil.getString( assessed_instalmentsCursor, "adhoc_type" ), 					   
					   IDataUtil.getString( assessed_instalmentsCursor, "amount" ),
					   IDataUtil.getString( assessed_instalmentsCursor, "contrib_amount" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "recovered_amount" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "UNCLAIMED" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "net_amount" ),
					   IDataUtil.getString( assessed_instalmentsCursor, "overpayment_amount"), 
					   IDataUtil.getString( assessed_instalmentsCursor, "payment_addr" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "payment_status" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "payment_date" ),
					   IDataUtil.getString( assessed_instalmentsCursor, "returned" )
					};	
					tableList.add(tableOneRow);									
					assessed_instalmentsCursor.destroy();		
				}	
			} else {
				for ( int k = 0; k < assessed_instalments.length; k++ )
				{
					IDataCursor assessed_instalmentsCursor = assessed_instalments[k].getCursor();
										
					String[] tableOneRow = {
					   IDataUtil.getString( assessed_instalmentsCursor, "payment_due_date" ), 							   
					   IDataUtil.getString( assessed_instalmentsCursor, "amount" ),
					   IDataUtil.getString( assessed_instalmentsCursor, "contrib_amount" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "recovered_amount" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "UNCLAIMED" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "net_amount" ),
					   IDataUtil.getString( assessed_instalmentsCursor, "overpayment_amount"), 
					   IDataUtil.getString( assessed_instalmentsCursor, "payment_addr" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "payment_status" ), 
					   IDataUtil.getString( assessed_instalmentsCursor, "payment_date" ),
					   IDataUtil.getString( assessed_instalmentsCursor, "returned" )
					};	
					tableList.add(tableOneRow);									
					assessed_instalmentsCursor.destroy();		
				}	
			}
		
			return tableList;			
		
		} catch (Exception e) {
			throw new Exception(e);
		}
	}
	// --- <<IS-END-SHARED>> ---
}

