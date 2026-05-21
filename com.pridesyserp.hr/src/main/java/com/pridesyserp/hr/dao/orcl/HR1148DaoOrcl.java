/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1148Dao;
import com.pridesyserp.hr.jpa.entity.HrServiceItem;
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
public class HR1148DaoOrcl implements HR1148Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
     @Autowired
    AuthService auth;

    @Autowired
    public HR1148DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public Map saveServiceItem(HrServiceItem data) {

        Map<String, Object> pram = new HashMap();

        pram.put("P_SERVICES_NO", data.SERVICES_NO);
        pram.put("P_STATUS_NO", data.STATUS_NO);
        pram.put("P_SERVICE_TYPE_NO", data.SERVICE_TYPE_NO);
        pram.put("P_REQ_FROM", data.REQ_FROM);
        pram.put("P_REMARKS", data.REMARKS);
        pram.put("P_MOBILE_NUMBER", data.MOBILE_NUMBER);
        pram.put("P_EMP_MOBILE", data.EMP_MOBILE);
        pram.put("P_APPROV_AMT", data.APPROV_AMT);
        pram.put("P_APPROVED_QTY", data.APPROVED_QTY);
        pram.put("P_REQUIRED_QTY", data.REQUIRED_QTY);
        pram.put("G_COMPANY_NO", auth.getCompanyNo());
        pram.put("G_USER_NO", auth.getUserNo());

//        Map result = spRepo.callProcedure(null, "PS_HR1148_SERVICEITEM_STATUPDT", pram);
        Map result = spRepo.callProcedure(null, "PS_HR1148_REQSTATUS_UPDATE", pram);
        return result;
    }
}