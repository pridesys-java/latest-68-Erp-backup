/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1126Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.pridesyserp.core.exception.AppEx;

@Repository
public class HR1126DaoOrcl implements HR1126Dao {

    private static Logger logger = LoggerFactory.getLogger(HR1126DaoOrcl.class);

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    
    @Autowired
    AuthService auth;

    @Autowired
    public HR1126DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
   public List<Map<String,Object>> getSourcInfoPrivilege(HashMap<String,Object> param){
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        params.put("userNo", param.get("USER_NO"));
        Long startTime = Calendar.getInstance().getTimeInMillis();

        try {
            sql.append("	SELECT SOURCE_NO, SOURCE_NAME, SOURCE_TYPE, SELECTED_USERS, SHARE_TYPE, SQL_TXT, SS_CREATOR,");
            sql.append("	       SS_CREATED_ON, SS_MODIFIER, SS_MODIFIED_ON, SS_OG_NO, COMPANY_NO,");
            sql.append("	       SS_UPLOADED_ON, SS_IS_DELETED, SS_IS_UPLOADED");
            sql.append("	  FROM HR_EDITOR_SOURCE WHERE SS_CREATOR = :userNo");
            List<Map<String,Object>> result = db.queryForList(sql.toString(), params);
            return result;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }

    }
   
}
