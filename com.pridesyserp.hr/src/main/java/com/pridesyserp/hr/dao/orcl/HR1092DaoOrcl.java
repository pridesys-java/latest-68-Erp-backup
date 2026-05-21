/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1092Dao;
import com.pridesyserp.hr.dto.HR1092Dto;
import com.pridesyserp.hr.jpa.entity.HrLeaveopbal;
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
public class HR1092DaoOrcl implements HR1092Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1092DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

 
    
    @Override
    public Map processGetEarnLEave(HR1092Dto data) {

        Map<String, Object> param = new LinkedHashMap();
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_JOIN_DATE",data.JOIN_DATE);
        param.put("P_PROCESS_TO_DATE", data.PROCESS_TO_DATE);
        param.put("P_LEAVE_NO", data.LEAVE_NO); 

        Map result = spRepo.callProcedure(null, "PG_HR1092_PROCESS_EL", param);

//        data.OP_DATE = ParserUtils.getDate(result, "P_OP_DATE");
//        data.OP_DATE_STR=ParserUtils.getString(result, "P_OP_DATE");
//        data.OBAL_HOUR = ParserUtils.getDouble(result, "P_OBAL_HOUR");
//        data.EARN_HOUR = ParserUtils.getDouble(result, "P_EARN_HOUR");
//        data.ENJOYED = ParserUtils.getLong(result, "P_ENJOYED");
//         data.CLOSING_FOR_NEXT = ParserUtils.getDouble(result, "P_CLOSING_FOR_NEXT");
//
        return result;

    }
}
    