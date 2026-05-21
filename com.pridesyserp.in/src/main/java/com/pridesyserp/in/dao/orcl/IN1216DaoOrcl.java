/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1216Dao;
import com.pridesyserp.in.jpa.entity.InPurreq;
import java.sql.Date;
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
public class IN1216DaoOrcl implements IN1216Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1216DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procApproval(InPurreq master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PREQ_NO", master.PREQ_NO);
        param.put("P_PREQ_STAT", master.PREQ_STAT);
        param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);
        Map result = spRepo.callProcedure(null, "PS_IN1113_APPROVE", param);
        return result;

    }

    @Override
    public String getPkId(String prefix, Date date) {

        Map<String, Object> param = new HashMap();
        param.put("P_JOIN_DATE", null);
        param.put("P_EMP_TYPE", null);
        param.put("P_COMPANY_NO", null);
        param.put("P_SUBMENU_ID", null);
        param.put("P_TAB_NAME", "IN_PURREQ");
        param.put("P_COL_NAME", "REQ_ID");
        param.put("P_PK_NO", null);
        param.put("P_PREFIX_CHAR", prefix);
        param.put("P_SYSDATE", date);
        param.put("P_KEY_VAL", null);

        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
        
        String pkId = spRepo.callFunctionString("FG_COM_PKID", param);
        return pkId;
    }

    @Override
    public Map procSubmitPurReq(Map<String, Object> data) {

        Map<String, Object> param01 = new HashMap();

        param01.put("P_PREQ_NO", Long.parseLong(data.get("PREQ_NO").toString()));
        param01.put("P_APRV_SUBMIT", Long.parseLong(data.get("APRV_SUBMIT").toString()));

        Map result = spRepo.callProcedure(null, "PS_IN1113_SUBMIT", param01);

        return result;
    }

    @Override
    public Map procPostInsert(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_PREQ_NO", Long.parseLong(data.get("PREQ_NO").toString()));
        param.put("P_BU_NO", Long.parseLong(data.get("PREQ_FROM").toString()));
        
        Map result = spRepo.callProcedure(null, "PS_IN1113_POST_INSERT", param);
        return result;

    }
    
    @Override
    public boolean checkIfChildExist(Map<String, Object> data){
        
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT APPROVAL_NO FROM IN_PURREQ_APPROVAL WHERE PREQ_NO = :PREQ_NO");
        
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
