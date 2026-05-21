/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1210Dao;
import com.pridesyserp.hr.jpa.entity.HrEmpTaxreturn;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on April 9th, 2022
 */
@Repository
public class HR1210DaoOrcl implements HR1210Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public HR1210DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

     @Override
    public Map procPostInsert(HrEmpTaxreturn data) {

        Map<String, Object> param = new HashMap();

        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_TIN_NO", data.TIN_NO);

        Map result = spRepo.callProcedure(null, "PS_HR1210_EMP_TIN_UPDATE", param);

        return result;

    }

}
