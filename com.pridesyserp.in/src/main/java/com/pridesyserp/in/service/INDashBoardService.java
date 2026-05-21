/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.INDashBoardDao;
import com.pridesyserp.in.dto.INDashBoard;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class INDashBoardService {

    @Autowired
    AuthService auth;

    @Autowired
    INDashBoardDao dao;

    @Transactional
    public List funcGetWoSummary(INDashBoard data) {
        List result = dao.funcGetWoSummary(data);
        return result;
    }

    @Transactional
    public List funcGetPurReqStatus(INDashBoard data) {
        List result = dao.funcGetPurReqStatus(data);
        return result;
    }

    @Transactional
    public List funcGetpurMatrix(INDashBoard data) {
        List result = dao.funcGetpurMatrix(data);
        return result;
    }

    @Transactional
    public List funcGetBudgetVsPurchase(INDashBoard data) {
        List result = dao.funcGetBudgetVsPurchase(data);
        return result;
    }

    @Transactional
    public List funcGetWotVsMrr(INDashBoard data) {
        List result = dao.funcGetWotVsMrr(data);
        return result;
    }

    @Transactional
    public List funcGetTopSuppReturn(INDashBoard data) {
        List result = dao.funcGetTopSuppReturn(data);
        return result;
    }

    @Transactional
    public List funcGetDeleveryOverDue(INDashBoard data) {
        List result = dao.funcGetDeleveryOverDue(data);
        return result;
    }

    @Transactional
    public List funcGetStockVsConsumer(INDashBoard data) {
        List result = dao.funcGetStockVsConsumer(data);
        return result;
    }
    
     @Transactional
    public List funcGetGroupItem(INDashBoard data) {
        List result = dao.funcGetGroupItem(data);
        return result;
    }


    //material dash board
    @Transactional
    public List funcGetMaterialStockValue(INDashBoard data) {
        List result = dao.funcGetMaterialStockValue(data);
        return result;
    }

    @Transactional
    public List funcGetMaterialIssuePending(INDashBoard data) {
        List result = dao.funcGetMaterialIssuePending(data);
        return result;
    }

    @Transactional
    public List funcGetInventoryPosition(INDashBoard data) {
        List result = dao.funcGetInventoryPosition(data);
        return result;
    }

    @Transactional
    public List funcGetItemReorder(INDashBoard data) {
        List result = dao.funcGetItemReorder(data);
        return result;
    }

    @Transactional
    public List funcGetReceiveOverDue(INDashBoard data) {
        List result = dao.funcGetReceiveOverDue(data);
        return result;
    }

    @Transactional
    public List funcGetExpiryBatchStatus(INDashBoard data) {
        List result = dao.funcGetExpiryBatchStatus(data);
        return result;
    }

    @Transactional
    public List funcGetStockVsConsump(INDashBoard data) {
        List result = dao.funcGetStockVsConsump(data);
        return result;
    }

    @Transactional
    public List funcGetAgingStatus(INDashBoard data) {
        List result = dao.funcGetAgingStatus(data);
        return result;
    }

    @Transactional
    public List funcGetTopIssuedItems(INDashBoard data) {
        List result = dao.funcGetTopIssuedItems(data);
        return result;
    }
    
    @Transactional
    public List procSs1Today(INDashBoard data) {
        List result = dao.procSs1Today(data);
        return result;
    }

    @Transactional
    public List procS1Ss2Outstanding(INDashBoard data) {
        List result = dao.procS1Ss2Outstanding(data);
        return result;
    }
    
    @Transactional
    public List procFS1Ss3PurreqStatus(INDashBoard data) {
        List result = dao.procSs3PurReqStatus(data);
        return result;
    }

    @Transactional
    public List procFS1Ss4WoStatus(INDashBoard data) {
        List result = dao.procSs4WoStatus(data);
        return result;
    }

    @Transactional
    public List funcGetStoreStock(INDashBoard data) {
        List result = dao.funcGetStoreStock(data);
        return result;
    }

    @Transactional
    public List funcGetStoreStockMn(INDashBoard data) {
        List result = dao.funcGetStoreStockMn(data);
        return result;
    }

    @Transactional
    public List procS1Ss5OutstandingDtl(INDashBoard data) {
        List result = dao.getProcS1Ss5OutstandingDtl(data);
        return result;
    }

    @Transactional
    public List funcExpiryBatchStockMn(INDashBoard data) {
        List result = dao.funcGetExpiryBatchStockMn(data);
        return result;
    }

    @Transactional
    public List funcBatchUpcomingExpiredMn(INDashBoard data) {
        List result = dao.funcGetBatchUpcomingExpiredMn(data);
        return result;
    }

    @Transactional
    public List funcMaterialConsump(INDashBoard data) {
        List result = dao.funcGetMaterialConsump(data);
        return result;
    }

    @Transactional
    public List procS1Ss6Todaydtl(INDashBoard data) {
        List result = dao.procGetS1Ss6Todaydtl(data);
        return result;
    }

    @Transactional
    public List procS1Ss4WoStatusdtl(INDashBoard data) {
        List result = dao.procGetS1Ss4WoStatusdtl(data);
        return result;
    }

    @Transactional
    public List procS1Ss3PurReqStatusdtl(INDashBoard data) {
        List result = dao.procGetS1Ss3PurReqStatusdtl(data);
        return result;
    }
}
