
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1285Dao;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InReq;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuanul
 */
@Repository
public class IN1285DaoOrcl implements IN1285Dao{
    
    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1285DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procGetTaskList(InReq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_STATUS_NO", master.STATUS_NO);
        param.put("P_REQ_FROM", master.REQ_FROM);
        param.put("P_REQ_STATUS", master.REQ_STATUS);
        param.put("P_REQ_NO", master.REQ_NO);
        param.put("P_REQ_FROM_NAME", master.REQ_FROM_NAME);
        param.put("P_REQ_DATE", master.REQ_DATE);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PG_IN1285_TASK_LIST", param);
        return result;

    }

    @Override
    public Map procrReqStatusUpdate(InReq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", master.REQ_NO);
        param.put("P_STATUS_NO", master.STATUS_NO);
        param.put("P_REMARKS", master.REMARKS);
        param.put("P_BU_NO", master.BU_NO);      
        param.put("P_APPLY_BY", master.APPLY_BY);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
  

        Map result = spRepo.callProcedure(null, "PS_IN1285_REQ_STATUS_UPDATE", param);
        return result;

    }
    
     @Override
    public Map getItemQtyList(InPurreqdtl master) {
        Map<String, Object> param = new HashMap();
        param.put("P_PREQ_NO", master.PREQ_NO);
        param.put("P_ITEM_NO", master.ITEM_NO);
              
        Map result = spRepo.callFunctionMap(null, "FG_IN1285_ITEM_QTY_LIST", param);
        master.OLD_PREQDTL_NO = ParserUtils.getLong(result, "PREQDTL_NO");       
         return result;

    }
    
}
