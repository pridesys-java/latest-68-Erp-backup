/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dao.orcl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.PF1021Dao;
import com.pridesyserp.hr.dto.HrPF1021PfOpdtlTableTypeDto;
import com.pridesyserp.hr.jpa.entity.PfOpeningDtl;
import com.pridesyserp.hr.jpa.entity.PfOpeningMst;
import io.jsonwebtoken.lang.Assert;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import oracle.jdbc.OracleConnection;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;
import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PF1021DaoOrcl implements PF1021Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public PF1021DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public boolean deleteByData(PfOpeningMst data) {
        try {
            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();

            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            Map<String, Object> params = new HashMap<>();
            params.put("OPENING_MST_NO", data.OPENING_MST_NO);
            String sqldtl = "DELETE FROM PF_OPENING_DTL WHERE OPENING_MST_NO=:OPENING_MST_NO";
            try {
                db.update(sqldtl, params);
            } catch (Exception e) {
                return false;
            }
            String sqldtl1 = "DELETE FROM PF_OPENING_MST WHERE OPENING_MST_NO=:OPENING_MST_NO";
            try {
                db.update(sqldtl1, params);
            } catch (Exception e) {
                return false;
            }
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(PF1021DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    ;
    
    @Override
    public boolean deleteByDtlData(PfOpeningDtl data) {

        try {
            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();

            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);

            Map<String, Object> params = new HashMap<>();
            params.put("OPENING_DTL_NO", data.OPENING_DTL_NO);
            String sqldtl = " DELETE FROM PF_OPENING_DTL WHERE OPENING_DTL_NO = :OPENING_DTL_NO";

            try {
                db.update(sqldtl, params);
            } catch (Exception e) {
                return false;
            }

            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(PF1021DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }

    }

    ;
    
    @Override
    public Map processData(PfOpeningMst data) {
        Map<String, Object> inParams = new HashMap<>();
        Map<String, Object> result = new HashMap<>();
        String procedureName = "PG_PF1021_OPENING_BAL_PROCESS";
        try {
            List<PfOpeningDtl> pfOpeningDtl = data.PfOpeningDtl;
            List<HrPF1021PfOpdtlTableTypeDto> hrPF1021PfOpdtlTableTypeDto = new ArrayList<>();

            inParams.put("P_OPENING_MST_NO", data.OPENING_MST_NO);
            inParams.put("P_PERIOD_NO", data.PERIOD_NO);
            inParams.put("P_MST_CLOSING_STATUS", data.CLOSING_STATUS);
            inParams.put("P_OPENING_DTL_SELECT", data.P_OPENING_DTL_SELECT);
            inParams.put("P_STATUS", data.P_STATUS);
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonArray = "{\"GET_DTL\":" + objectMapper.writeValueAsString(pfOpeningDtl) + "}";
            inParams.put("P_OPENING_DTL", jsonArray);
            result = spRepo.callProcedure(null, procedureName, inParams);
            return result;
        } catch (Exception ex) {
            Logger.getLogger(PF1021DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        } finally {
            return result;
        }

    }
    
    @Override
    public Map processCheck(PfOpeningMst data) {
        Map<String, Object> inParams = new HashMap<>();
        Map<String, Object> result = new HashMap<>();
        String procedureName = "PG_PF1021_OPENING_BAL_PROCESS_CHECK";
        try {
            List<PfOpeningDtl> pfOpeningDtl = data.PfOpeningDtl;
            List<HrPF1021PfOpdtlTableTypeDto> hrPF1021PfOpdtlTableTypeDto = new ArrayList<>();

            inParams.put("P_OPENING_MST_NO", data.OPENING_MST_NO);
            inParams.put("P_PROFIT_DISTRIBUTION", data.PROFIT_DISTRIBUTION);
            inParams.put("P_PERIOD_NO", data.PERIOD_NO);
            inParams.put("P_MST_CLOSING_STATUS", data.CLOSING_STATUS);
            inParams.put("P_OPENING_DTL_SELECT", data.P_OPENING_DTL_SELECT);
            inParams.put("P_STATUS", data.P_STATUS);
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonArray = "{\"GET_DTL\":" + objectMapper.writeValueAsString(pfOpeningDtl) + "}";
            inParams.put("P_OPENING_DTL", jsonArray);
            result = spRepo.callProcedure(null, procedureName, inParams);
            return result;
        } catch (Exception ex) {
            Logger.getLogger(PF1021DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        } finally {
            return result;
        }

    }

}
