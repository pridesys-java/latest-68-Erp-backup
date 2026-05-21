/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1055Dao;
import com.pridesyserp.hr.jpa.entity.HrReq;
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
public class HR1055DaoOrcl implements HR1055Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1055DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }


 @Override
    public Map processUpdateData(HrReq data) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", data.REQ_NO);
        param.put("P_STATUS_NO", data.STATUS_NO);
        param.put("P_REMARKS", data.REMARKS);
        param.put("P_SUBMENU_ID", "HR_1055");
        param.put("P_APP_PROCESSTYPE_NO","5032000009");
        param.put("P_REQ_BY", data.REQ_BY);
        param.put("P_BU_NO", data.BU_NO);       

        Map result = spRepo.callProcedure(null, "PS_HR1055_REQSTATUS_UPDATE", param);
        return result;

    }
}
