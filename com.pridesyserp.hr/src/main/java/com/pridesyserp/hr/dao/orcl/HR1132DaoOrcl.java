/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.DateUtils;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1132Dao;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 *  HR_1132  Mobile Allowance Process
 */
@Repository
public class HR1132DaoOrcl implements HR1132Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public HR1132DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map processMobileAllow(Map<String, Object> data) {

        Map<String, Object> pram = new HashMap();

        Date stDate = ParserUtils.getDate(data, "P_START_DATE");
        Date endDate = ParserUtils.getDate(data, "P_END_DATE");
        pram.put("P_START_DATE", stDate);
        pram.put("P_END_DATE", endDate);
        pram.put("P_COMPANY_NO", auth.getCompanyNo());

        Map result = spRepo.callProcedure(null, "PS_HR1132_MOBILE_ALLOW_PROCESS", pram);
        return result;
    }
    
    @Override
    public Map saveTempAttnMatch(Map<String, Object> data) {
        Map result ;
        List tempAttn = (List<Map<String, Object>>) data.get("data");
        Map<String, Object> map = new HashMap();
        for (Iterator it = tempAttn.iterator(); it.hasNext();) {
            Map<String, Object> object = (Map<String, Object>) it.next();
            map = ParserUtils.mapCheckedNull(object);
//            String attnDate = map.get("P_ATTN_DATE").toString();
            String attnDate = map.get("P_ATTN_DATE_V2").toString();
            
            String attnTime = map.get("P_ATTN_TIME").toString();
            
//            Date attnDate=DateUtils.toSqlDateFromYYYYMMDDTHHMMSSSSSZZZZ(dateValue);
//            Date attnDate = ParserUtils.getDate(map, "P_ATTN_DATE");
            String cardNo = ParserUtils.getString(map, "P_CARD_NO");
            String machineId = ParserUtils.getString(map, "P_MACHINE_ID");
            String msg = ParserUtils.getString(map, "P_MSG");

            Map<String, Object> param = new HashMap();
            param.put("P_ATTN_DATE", attnDate+" "+attnTime);
            param.put("P_CARD_NO", cardNo);

            param.put("P_MACHINE_ID", machineId);
            param.put("P_MSG", msg);

            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());

            result = spRepo.callProcedure(null, "PS_HR1141_ATTN_TEMPATTN_MACH", param);
           // return result;
        }
        return data;
    }

}
