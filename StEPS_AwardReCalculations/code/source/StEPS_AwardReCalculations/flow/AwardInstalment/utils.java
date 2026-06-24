package StEPS_AwardReCalculations.flow.awardInstalment;

// -----( IS Java Code Template v1.2
// -----( CREATED: 26/08/2010 10:09:17 BST
// -----( ON-HOST: saas20

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import java.math.*;
// --- <<IS-END-IMPORTS>> ---

public final class utils

{
	// ---( internal utility methods )---

	final static utils _instance = new utils();

	static utils _newInstance() { return new utils(); }

	static utils _cast(Object o) { return (utils)o; }

	// ---( server methods )---




	public static final void js_getInstAmount (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(js_getInstAmount)>> ---
		// @subtype unknown
		// @sigtype java 3.5
		// [i] field:0:required newInst
		// [i] field:0:required oldInst
		// [i] field:0:required totalPaid
		// [i] field:0:required oldPaid
		// [o] field:0:required new_instAmount
		
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	newInst = IDataUtil.getString( pipelineCursor, "newInst" );
			String	oldInst = IDataUtil.getString( pipelineCursor, "oldInst" );
			String	totalPaid = IDataUtil.getString( pipelineCursor, "totalPaid" );
			String	oldPaid = IDataUtil.getString( pipelineCursor, "oldPaid" );
		pipelineCursor.destroy();
		                // conversion from string to integer ...
		
				int	newInstI = Integer.parseInt(newInst.trim()); 
				int	oldInstI = Integer.parseInt(oldInst.trim());
				int	totalPaidI = Integer.parseInt(totalPaid.trim());
				int	oldPaidI = Integer.parseInt(oldPaid.trim());
				
				int new_instAmountI;
				
				if((newInstI > oldInstI) && (totalPaidI > oldPaidI)) {
					if(Math.min((newInstI - oldInstI), (totalPaidI - oldPaidI)) <= 0) {new_instAmountI = 0;}
					else new_instAmountI = (Math.min((newInstI - oldInstI), (totalPaidI-oldPaidI)));
					
				} else {
					new_instAmountI = 0;
				}
		               // return the result as a string to the calling service 
		               String new_instAmount = Integer.toString(new_instAmountI);
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "new_instAmount", new_instAmount );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}
}

