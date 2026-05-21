/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.gr.dao.GR1802Dao;
import com.pridesyserp.gr.jpa.entity.GrBblc;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class GR1802DaoOrcl implements GR1802Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
  

    @Autowired
    public GR1802DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    @Override
    public Map procCreateAmendement(GrBblc master) {

        Map<String, Object> param = new HashMap();
        param.put("P_BBLC_NO", master.BBLC_NO);
        param.put("P_AMENDMENT_NO", master.AMENDMENT_NO);

        Map result = spRepo.callProcedure(null, "PS_GR1802_CREATE_AMENDMENT", param);
        return result;

    }

    @Override
    public Map procBblcDelete(GrBblc master) {

        Map<String, Object> param = new HashMap();
        param.put("P_BBLC_NO", master.BBLC_NO);
        param.put("P_STATUS_NO", master.STATUS_NO);
        param.put("P_ALERT_NO", master.ALERT_NO);
        param.put("P_IF_BBLC_APPROVAL_LAYER_EXIST", master.IF_BBLC_APPROVAL_LAYER_EXIST);
        param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);

        Map result = spRepo.callProcedure(null, "PS_GR1802_BBLC_DELETE", param);
        return result;

    }

    @Override
    public Map procPendingTaskList(GrBblc master) {

        Map<String, Object> param = new HashMap();
        param.put("P_BBLC_NO", master.BBLC_NO);
        param.put("P_SUBMENU_ID", "GR_1802");
        param.put("P_APP_PROCESSTYPE_NO", master.APP_PROCESSTYPE_NO);

        Map result = spRepo.callProcedure(null, "PS_GR1802_PENDING_TASK_LIST", param);
        return result;

    }

    @Override
    public Map procPassApprove(GrBblc master) {

        Map<String, Object> param = new HashMap();
        param.put("P_BBLC_NO", master.BBLC_NO);
        param.put("P_STATUS_NO", master.STATUS_NO);
        param.put("P_REMARKS", master.REMARKS);

        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_GR1802_PASS_APPROVE", param);
        return result;

    }
    
     @Override
    public Map procApprove(GrBblc master) {

         Map<String, Object> param = new HashMap();
         param.put("P_BBLC_NO", master.BBLC_NO);
         param.put("P_APPROVE_BY", master.APPROVE_BY);
         param.put("P_ISSUING_BANK_NO", master.ISSUING_BANK_N);

         param.put("P_BBLC_ID", master.BBLC_ID);
         param.put("P_BBLC_VAL", master.BBLC_VAL);
         param.put("P_SUM_PI_VAL", master.SUM_PI_VAL);

         param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);
         param.put("P_APP_FLAG", master.APP_FLAG);

         param.put("G_COMPANY_NO", auth.getCompanyNo());
         param.put("G_USER_NO", auth.getUserNo());
        

        Map result = spRepo.callProcedure(null, "PS_GR1802_APPROVE", param);
        return result;

    }
    
     @Override
    public GrBblc processPromotionMass(GrBblc data) {

        Map<String, Object> param = new HashMap();
        param.put("P_PI_NO", data.PI_NO);
        param.put("P_BBLC_NO", data.BBLC_NO);
        
        Map result = spRepo.callFunctionMap(null, "FG_GR1802_PI_CHK", param);

        data.PI_CHK = ParserUtils.getLong(result, "PI_CHK");
        
        if (data.PI_CHK ==null)
        {
            data.PI_CHK=0L;
        }
       

        return data;

    }
    
    
     @Override
    public Map procNotifyMarchent(Long bblcNo) {

        Map<String, Object> param = new HashMap();
        param.put("P_BBLC_NO", bblcNo);       

        Map result = spRepo.callProcedure(null, "PS_GR1802_NOTIFY_MARCHENT", param);
        return result;

    }
}
