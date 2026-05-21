/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1163Dao;
import com.pridesyserp.hr.jpa.entity.HrPolempMaster;
import java.sql.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class HR1163DaoOrcl implements HR1163Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1163DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map processSaveEmp(HrPolempMaster data) {

        Map<String, Object> param = new LinkedHashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_POLEMPMASTER_NO", data.POLEMPMASTER_NO);
        param.put("P_EFFECT_DATE", data.EFFECT_DATE);        
        param.put("P_ENTRY_DATE", data.ENTRY_DATE);
        param.put("P_JOIN_DATE", data.JOIN_DATE);
        param.put("P_ROSTER_CHK", data.ROSTER_CHK);

        Map result = spRepo.callProcedure(null, "PS_HR1163_INS_UPD_HR_POLEMP", param);
        return result;

    }
    
    @Override
    public Map processAutoRoster(Long polEmpMasterNo, Date stDate, Date endDate, Long alertOption) {

        Map<String, Object> param = new LinkedHashMap();
        param.put("P_POLEMPMASTER_NO", polEmpMasterNo);
        param.put("P_ST_DATE", stDate);
        param.put("P_END_DATE", endDate);
        param.put("P_ALERT_OPTION", alertOption);

        Map result = spRepo.callProcedure(null, "PS_HR1163_ATTNSCHEDULE_PROCESS", param);
        return result;

    }
   
}
