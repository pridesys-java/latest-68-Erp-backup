/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.INDashBoardDao;
import com.pridesyserp.in.dto.INDashBoard;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class INDashBoardDaoOrcl implements INDashBoardDao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public INDashBoardDaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List funcGetWoSummary(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        List result01 = spRepo.callFunctionForList("K_PURCHASE_MGT_DASHBOARD", "FG_WO_SUMMARY", pram01);
        return result01;
    }

    @Override
    public List funcGetPurReqStatus(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        List result01 = spRepo.callFunctionForList("K_PURCHASE_MGT_DASHBOARD", "FG_PURREQ_STATUS", pram01);
        return result01;
    }

    @Override
    public List funcGetpurMatrix(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        List result01 = spRepo.callFunctionForList("K_PURCHASE_MGT_DASHBOARD", "FG_PURMATRIX", pram01);
        return result01;
    }

    @Override
    public List funcGetBudgetVsPurchase(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        List result01 = spRepo.callFunctionForList("K_PURCHASE_MGT_DASHBOARD", "FG_BUDGET_VS_PURCHASE", pram01);
        return result01;
    }

    @Override
    public List funcGetWotVsMrr(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        List result01 = spRepo.callFunctionForList("K_PURCHASE_MGT_DASHBOARD", "FG_WO_VS_MRR", pram01);
        return result01;
    }

    @Override
    public List funcGetTopSuppReturn(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        List result01 = spRepo.callFunctionForList("K_PURCHASE_MGT_DASHBOARD", "FG_TOP_SUPP_RETURN", pram01);
        return result01;
    }

    @Override
    public List funcGetDeleveryOverDue(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        List result01 = spRepo.callFunctionForList("K_PURCHASE_MGT_DASHBOARD", "FG_DELIVERY_OVERDUE", pram01);
        return result01;
    }

    @Override
    public List funcGetStockVsConsumer(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);

        List result01 = spRepo.callFunctionForList("K_PURCHASE_MGT_DASHBOARD", "FG_STOCK_VS_CONSUMP", pram01);
        return result01;
    }

    @Override
    public List funcGetGroupItem(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("G_COMPANY_NO", auth.getCompanyNo());
        pram01.put("G_USER_NO", auth.getUserNo());

        List result01 = spRepo.callFunctionForList("K_PURCHASE_MGT_DASHBOARD", "FG_GROUP_ITEM", pram01);
        return result01;
    }

    ////Meterial managment dashboard
    @Override
    public List funcGetMaterialStockValue(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_BU_NO", data.BU_NO);
        pram01.put("P_ITEM_NO", data.ITEM_NO);
        pram01.put("P_CATEGORY_NO", data.CATEGORY_NO);

        List result01 = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD", "FG_MATERIAL_IN_STOCK", pram01);
        return result01;
    }

    @Override
    public List funcGetMaterialIssuePending(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_ITEM_NO", data.ITEM_NO);
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);
        pram01.put("P_CATEGORY_NO", data.CATEGORY_NO);
        pram01.put("P_BU_NO", data.BU_NO);

        List result01 = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD", "FG_MATERIAL_ISSUE_PENDING", pram01);
        return result01;
    }

    @Override
    public List funcGetInventoryPosition(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_ITEM_NO", data.ITEM_NO);
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);
        pram01.put("P_BU_NO", data.BU_NO);
        pram01.put("P_CATEGORY_NO", data.CATEGORY_NO);

        List result01 = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD", "FG_INVENTORY_POSITION", pram01);
        return result01;
    }

    @Override
    public List funcGetItemReorder(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_ITEM_NO", data.ITEM_NO);
        pram01.put("P_CATEGORY_NO", data.CATEGORY_NO);
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);
        pram01.put("P_BU_NO", data.BU_NO);

        List result01 = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD", "FG_ITEM_REORDER", pram01);
        return result01;
    }

    @Override
    public List funcGetReceiveOverDue(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_ITEM_NO", data.ITEM_NO);
        pram01.put("P_CATEGORY_NO", data.CATEGORY_NO);
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);
        pram01.put("P_BU_NO", data.BU_NO);

        List result01 = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD", "FG_RECEIVE_OVERDUE", pram01);
        return result01;
    }

    @Override
    public List funcGetExpiryBatchStatus(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_ITEM_NO", data.ITEM_NO);
        pram01.put("P_CATEGORY_NO", data.CATEGORY_NO);
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);
        pram01.put("P_BU_NO", data.BU_NO);

        List result01 = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD", "FG_EXPIRY_BATCH_STATUS", pram01);
        return result01;
    }

    @Override
    public List funcGetStockVsConsump(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_ITEM_NO", data.ITEM_NO);
        pram01.put("P_CATEGORY_NO", data.CATEGORY_NO);
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);
        pram01.put("P_BU_NO", data.BU_NO);

        List result01 = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD", "FG_STOCK_VS_CONSUMP", pram01);
        return result01;
    }

    @Override
    public List funcGetAgingStatus(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_ITEM_NO", data.ITEM_NO);
        pram01.put("P_CATEGORY_NO", data.CATEGORY_NO);
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);
        pram01.put("P_BU_NO", data.BU_NO);
        pram01.put("P_WIP_FLAG", data.WIP_FLAG);
        pram01.put("P_STORE_GROUP_NO", data.STORE_GROUP_NO);
        pram01.put("P_BATCH_NO", data.BATCH_NO);
        pram01.put("P_GROUP_NO", data.GROUP_NO);

        List result01 = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD", "FG_ITEM_AGING_STATUS", pram01);
        return result01;
    }

    @Override
    public List funcGetTopIssuedItems(INDashBoard data) {

        Map<String, Object> pram01 = new HashMap();
        pram01.put("P_ITEM_NO", data.ITEM_NO);
        pram01.put("P_CATEGORY_NO", data.CATEGORY_NO);
        pram01.put("P_START_DATE", data.START_DATE);
        pram01.put("P_END_DATE", data.END_DATE);
        pram01.put("P_BU_NO", data.BU_NO);

        List result01 = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD", "FG_TOP_ISSUED_ITEM", pram01);
        return result01;
    }

    @Override
    public List procSs1Today(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_BU_NO", data.BU_NO);
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
        
        List result = spRepo.callProcedureForList("K_PURCHASE_USER_DASHBOARD","P_S1_SS1_TODAY", param);

        return result;

    }

    @Override
    public List procS1Ss2Outstanding(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_ST_DATE", data.ST_DATE);
        param.put("P_END_DATE", data.END_DATE);
        
        List result = spRepo.callProcedureForList("K_PURCHASE_USER_DASHBOARD","P_S1_SS2_OUTSTANDING", param);

        return result;
    }
    
    @Override
    public List procSs3PurReqStatus(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_ST_DATE", data.ST_DATE);
        param.put("P_END_DATE", data.END_DATE);
        
        List result = spRepo.callProcedureForList("K_PURCHASE_USER_DASHBOARD","P_S1_SS3_PUR_REQ_STATUS", param);

        return result;

    }
    
    @Override
    public List procSs4WoStatus(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_ST_DATE", data.ST_DATE);
        param.put("P_END_DATE", data.END_DATE);
        
        List result = spRepo.callProcedureForList("K_PURCHASE_USER_DASHBOARD","P_S1_SS4_WO_STATUS", param);

        return result;

    }
    
    @Override
    public List getProcS1Ss5OutstandingDtl(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
                                   
        param.put("P_DASHBOARD_DATA_NO", data.DASHBOARD_DATA_NO);
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_ST_DATE", data.ST_DATE);
        param.put("P_END_DATE", data.END_DATE);
        
        List result = spRepo.callProcedureForList("K_PURCHASE_USER_DASHBOARD","P_S1_SS5_OUTSTANDINGDTL", param);

        return result;

    }
    
    @Override
    public List funcGetStoreStock(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_START_DATE", data.START_DATE);
        param.put("P_END_DATE", data.END_DATE);
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_CATEGORY_NO", data.CATEGORY_NO);
        param.put("P_ITEM_NO", data.ITEM_NO);
        
        List result = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD","FG_STORE_STOCK", param);

        return result;

    }
    
    @Override
    public List funcGetStoreStockMn(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_START_DATE", data.START_DATE);
        param.put("P_END_DATE", data.END_DATE);
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_CATEGORY_NO", data.CATEGORY_NO);
        param.put("P_ITEM_NO", data.ITEM_NO);
        
        List result = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD","FG_STORE_STOCK_MN", param);

        return result;

    }
    
    @Override
    public List funcGetExpiryBatchStockMn(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_START_DATE", data.START_DATE);
        param.put("P_END_DATE", data.END_DATE);
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_CATEGORY_NO", data.CATEGORY_NO);
        param.put("P_ITEM_NO", data.ITEM_NO);
        
        List result = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD","FG_EXPIRY_BATCH_STOCK_MN", param);

        return result;
    }
    
    @Override
    public List funcGetBatchUpcomingExpiredMn(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_START_DATE", data.START_DATE);
        param.put("P_END_DATE", data.END_DATE);
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_CATEGORY_NO", data.CATEGORY_NO);
        param.put("P_ITEM_NO", data.ITEM_NO);
        
        List result = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD","FG_BATCH_UPCOMING_EXPIRED_MN", param);

        return result;
    }
    
    @Override
    public List funcGetMaterialConsump(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_START_DATE", data.START_DATE);
        param.put("P_END_DATE", data.END_DATE);
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_CATEGORY_NO", data.CATEGORY_NO);
        param.put("P_ITEM_NO", data.ITEM_NO);
        
        List result = spRepo.callFunctionForList("K_INVENTORY_MGT_DASHBOARD","FG_MATARIAL_CONSUMP", param);

        return result;
    }
    
    @Override
    public List procGetS1Ss6Todaydtl(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_DASHBOARD_DATA_NO", data.DASHBOARD_DATA_NO);
        param.put("P_BU_NO", data.BU_NO);
        
        List result = spRepo.callProcedureForList("K_PURCHASE_USER_DASHBOARD","P_S1_SS6_TODAYDTL", param);

        return result;
    }
    
    @Override
    public List procGetS1Ss4WoStatusdtl(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_TASK_NAME", data.TASK_NAME);
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_ST_DATE", data.ST_DATE);
        param.put("P_END_DATE", data.END_DATE);
        
        List result = spRepo.callProcedureForList("K_PURCHASE_USER_DASHBOARD","P_S1_SS4_WO_STATUSDTL", param);

        return result;
    }
    
    @Override
    public List procGetS1Ss3PurReqStatusdtl(INDashBoard data) {
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_TASK_NAME", data.TASK_NAME);
        param.put("P_BU_NO", data.BU_NO);
        param.put("P_ST_DATE", data.ST_DATE);
        param.put("P_END_DATE", data.END_DATE);
        
        List result = spRepo.callProcedureForList("K_PURCHASE_USER_DASHBOARD","P_S1_SS3_PUR_REQ_STATUSDTL", param);

        return result;
    }
    
}
