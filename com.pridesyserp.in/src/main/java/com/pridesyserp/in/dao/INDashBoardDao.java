/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.dto.INDashBoard;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author LENOVO
 */
public interface INDashBoardDao extends BaseDao {

    List funcGetWoSummary(INDashBoard data);

    List funcGetPurReqStatus(INDashBoard data);

    List funcGetpurMatrix(INDashBoard data);

    List funcGetBudgetVsPurchase(INDashBoard data);

    List funcGetWotVsMrr(INDashBoard data);

    List funcGetTopSuppReturn(INDashBoard data);

    List funcGetDeleveryOverDue(INDashBoard data);

    List funcGetStockVsConsumer(INDashBoard data);
    List funcGetGroupItem(INDashBoard data);

    //Material
    List funcGetMaterialStockValue(INDashBoard data);

    List funcGetMaterialIssuePending(INDashBoard data);

    List funcGetInventoryPosition(INDashBoard data);

    List funcGetItemReorder(INDashBoard data);

    List funcGetReceiveOverDue(INDashBoard data);

    List funcGetExpiryBatchStatus(INDashBoard data);

    List funcGetStockVsConsump(INDashBoard data);

    List funcGetAgingStatus(INDashBoard data);

    List funcGetTopIssuedItems(INDashBoard data);
    
    List procSs1Today(INDashBoard data);
    
    List procS1Ss2Outstanding(INDashBoard data);
    
    List procSs3PurReqStatus(INDashBoard data);
    
    List procSs4WoStatus(INDashBoard data);
    
    List funcGetStoreStock(INDashBoard data);
    
    List funcGetStoreStockMn(INDashBoard data);
    
    List getProcS1Ss5OutstandingDtl(INDashBoard data);
    
    List funcGetExpiryBatchStockMn(INDashBoard data);
    
    List funcGetBatchUpcomingExpiredMn(INDashBoard data);
    
    List funcGetMaterialConsump(INDashBoard data);
    
    List procGetS1Ss6Todaydtl(INDashBoard data);
    
    List procGetS1Ss4WoStatusdtl(INDashBoard data);
    
    List procGetS1Ss3PurReqStatusdtl(INDashBoard data);
}
