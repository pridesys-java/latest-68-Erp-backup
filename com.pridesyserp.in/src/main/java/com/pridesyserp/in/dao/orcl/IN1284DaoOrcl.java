package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1284Dao;
import com.pridesyserp.in.jpa.entity.InReq;
import java.sql.Date;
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
public class IN1284DaoOrcl implements IN1284Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1284DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procApproved(InReq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", master.REQ_NO);
        param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);

        Map result = spRepo.callProcedure(null, "PS_IN1284_APPROVE", param);
        return result;

    }

    @Override
    public Map procrCreateForwardedReq(InReq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", master.REQ_NO);
        param.put("P_REQ_TO", master.REQ_TO);
        param.put("P_COST_NO", master.COST_NO);
        param.put("P_REQ_BY", master.REQ_BY);

        Map result = spRepo.callProcedure(null, "PS_IN1284_CREATE_FORWARDREQ", param);
        return result;

    }

    @Override 
    public String getPkId(String submenu, String keyVal) {    
        
        Map<String, Object> param = new HashMap();
        param.put("P_JOIN_DATE", null);
        param.put("P_EMP_TYPE", null);
        param.put("P_COMPANY_NO", null);
        param.put("P_SUBMENU_ID", submenu);
        param.put("P_TAB_NAME", null);
        param.put("P_COL_NAME", null);
        param.put("P_PK_NO", null);
        param.put("P_PREFIX_CHAR", null);
        param.put("P_SYSDATE", null);
        param.put("P_KEY_VAL", keyVal);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
      
        String pkId = spRepo.callFunctionString("FG_COM_PKID", param);
        return pkId;
    }
    
    @Override
    public Map procSubmitReqDao(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        
        param.put("P_REQ_NO", Long.parseLong(data.get("REQ_NO").toString()));
        param.put("P_APRV_SUBMIT", Long.parseLong(data.get("APRV_SUBMIT").toString()));

        Map result = spRepo.callProcedure(null, "PS_IN1284_SUBMIT", param);
        return result;

    }
    
    @Override
    public Map procPostInsert(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", Long.parseLong(data.get("REQ_NO").toString()));
        param.put("P_BU_NO", Long.parseLong(data.get("REQ_FROM").toString()));
        
        Map result = spRepo.callProcedure(null, "PS_IN1284_POST_INSERT", param);
        return result;

    }
    
        
    @Override
    public boolean checkIfChildExist(Map<String, Object> data){
        
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT APPROVAL_NO FROM IN_REQAPPROVAL WHERE REQ_NO = :REQ_NO");
        
        try{
            Map res = db.queryForMap(sql.toString(), data);
            
            if (!res.isEmpty()){
                return true;
            }else return false;
            
        }catch(Exception e){
            return false;
        }
        
    }

}
