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
import com.pridesyserp.hr.dao.HR1059Dao;
import com.pridesyserp.hr.dto.HR1059Dto;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * Manual Attendance Register ( HR_1059)
 */
@Repository
public class HR1059DaoOrcl implements HR1059Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
      @Autowired
    AuthService auth;

    @Autowired
    public HR1059DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public  HR1059Dto saveAttndenceRp(HR1059Dto attnDto) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("EMP_NO", attnDto.EMP_NO);
        params.put("EMP_NAME_ID", attnDto.EMP_NAME_ID);
        params.put("JOBTITLE", attnDto.JOBTITLE);
        params.put("BU_NAME", attnDto.BU_NAME);
        params.put("ATTN_DATE", attnDto.ATTN_DATE);
        params.put("SHIFT", attnDto.SHIFT);
        params.put("SHIFT_IN_TIME", attnDto.SHIFT_IN_TIME);
        params.put("SHIFT_OUT_TIME", attnDto.SHIFT_OUT_TIME);
        params.put("DURATION", attnDto.DURATION);
        params.put("IN_TIME", attnDto.IN_TIME);
        params.put("OUT_TIME", attnDto.OUT_TIME);
        params.put("STATUS", attnDto.STATUS); 
        
        

        if (attnDto.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
           // attnDto.EMP_NO = db.queryForObject(" SELECT S_HR_ATTENDANCE_REP.NEXTVAL  FROM DUAL ", params1, Long.class);
            params.put("EMP_NO", attnDto.EMP_NO);
            sql.append("  INSERT INTO HR_ATTENDANCE_REP   (EMP_NO,");
            sql.append("  EMP_NAME_ID,");
            sql.append("  JOBTITLE,");
            sql.append("  BU_NAME,");
            sql.append("  ATTN_DATE,");
            sql.append("  SHIFT,");
            sql.append("  SHIFT_IN_TIME,");
            sql.append("  SHIFT_OUT_TIME,");
            sql.append("  DURATION,");
            sql.append("  IN_TIME,");
            sql.append("  OUT_TIME,");                         
            sql.append("  STATUS)");
            sql.append("  VALUES (:EMP_NO,");
          sql.append("  :EMP_NAME_ID,");
            sql.append("  :JOBTITLE,");
            sql.append("  :BU_NAME,");
            sql.append("  :ATTN_DATE,");
            sql.append("  :SHIFT,");
            sql.append("  :SHIFT_IN_TIME,");
            sql.append("  :SHIFT_OUT_TIME,");
            sql.append("  :DURATION,");
            sql.append("  :IN_TIME,");
            sql.append("  :OUT_TIME,");                    
            sql.append("  :STATUS)");

            db.update(sql.toString(), params);
            attnDto.SQL_STATE = KEY.SQL_UPDATE;

        } else if (attnDto.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE HR_ATTENDANCE_REP");
            sql.append(" SET EMP_NAME_ID = :EMP_NAME_ID,");
            sql.append("  JOBTITLE=:JOBTITLE,");
            sql.append("  BU_NAME=:BU_NAME,");
            sql.append(" ATTN_DATE= :ATTN_DATE,");
            sql.append("  SHIFT=:SHIFT,");
            sql.append(" SHIFT_IN_TIME= :SHIFT_IN_TIME,");
            sql.append("  SHIFT_OUT_TIME=:SHIFT_OUT_TIME,");          
            sql.append("  DURATION=:DURATION,");
            sql.append(" IN_TIME= :IN_TIME,");
            sql.append(" OUT_TIME= :OUT_TIME,"); 
            sql.append(" STATUS = :STATUS");
            //   sql.append(" SS_COMPANY_NO = :SS_COMPANY_NO");
            sql.append(" WHERE LEAVETRAN_NO = :LEAVETRAN_NO");

            //sql.append(" SELECT BRANCH_NAME FROM AC_BANK WHERE BANK_NO  = :SUBBANK_OF");
            db.update(sql.toString(), params);
        } else if (attnDto.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM HR_LEAVETRAN WHERE LEAVETRAN_NO = :LEAVETRAN_NO");
            db.update(sql.toString(), params);
        }

        return attnDto;

    }
    
    
    
    //need
       @Override
    public HrAttendance saveAttendanceCorrection(HrAttendance master) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_NO", master.EMP_NO);
        param.put("P_JOBTITLE_NO", master.JOBTITLE_NO);
        param.put("P_BU_NO", master.BU_NO); 
        param.put("P_BU_CHK_ALL", master.CHK_BU_ALL);
        param.put("P_BU_NO_ALL", master.BU_NO_ALL);
        param.put("P_SHIFT_NO", master.SHIFT_NO);
        param.put("P_LINE_NO", master.LINE_NO);
        param.put("P_FLOOR_NO", master.FLOOR_NO);
        param.put("P_JOBTYPE_NO", master.JOBTYPE_NO);
        param.put("P_HR_TYPE", master.HR_TYPE);
        param.put("P_JOIN_ST_DATE", master.JOIN_ST_DATE);
        param.put("P_JOIN_END_DATE", master.JOIN_END_DATE);
        param.put("P_ST_DATE", master.START_DT);
        param.put("P_END_DATE", master.END_DATE);
        param.put("P_ADJUSTED_HR", master.ADJUSTED_HR);
        param.put("P_ADJUSTED_WITH", master.ADJUSTED_WITH);
        param.put("P_ADJUSTED_TYPE", master.ADJUSTED_TYPE);
        param.put("P_ABSENT_ENTRY", master.ABSENT_ENTRY);
        param.put("P_JOBLOC_NO", master.JOBLOC_NO);
        param.put("P_GRANTSEARCHPRIV", master.GRANTSEARCHPRIV);

        Map result = spRepo.callProcedure(null, "PS_HR1059_ATTN_CORRECTION", param);

        master.OUT_STATUS = ParserUtils.getString(result, "P_OUT_STATUS");
        master.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");

        return master;
    }

    //need
     @Override
    public List getOtStatus(HrAttendance hrattendance) {

        //Start QUERY1
        Map<String, Object> pram_01 = new HashMap();
        pram_01.put("P_ST_DATE", hrattendance.START_DT);
        pram_01.put("P_END_DATE", hrattendance.END_DATE);
        pram_01.put("P_EMP_NO", hrattendance.EMP_NO);
        pram_01.put("P_JOIN_DATE", hrattendance.JOIN_DATE);
        pram_01.put("P_JOIN_TO_DATE", hrattendance.JOIN_TO_DATE);
        pram_01.put("P_JOBTITLE_NO", hrattendance.JOBTITLE_NO);
        pram_01.put("P_SHIFT_NO", hrattendance.SHIFT_NO);
        pram_01.put("P_JOBTYPE_NO", hrattendance.JOBTYPE_NO);
        pram_01.put("P_LINE_NO", hrattendance.LINE_NO);
        pram_01.put("P_FLOOR_NO", hrattendance.FLOOR_NO);
        pram_01.put("P_JOBLOC_NO", hrattendance.JOBLOC_NO);
        pram_01.put("P_HR_TYPE_NO", hrattendance.HR_TYPE_NO);
        pram_01.put("P_BU_NO", hrattendance.BU_NO);
        pram_01.put("P_CHK_BU_ALL", hrattendance.CHK_BU_ALL);
        pram_01.put("P_BU_NO_ALL", hrattendance.BU_NO_ALL);
        pram_01.put("P_SHIFT_MISMATCH", hrattendance.SHIFT_MISMATCH);
        pram_01.put("P_HP", hrattendance.HP);
        pram_01.put("P_WP", hrattendance.WP);
        pram_01.put("P_LV", hrattendance.LV);
        pram_01.put("P_PR", hrattendance.PR);
        pram_01.put("P_INTIME_MISS", hrattendance.INTIME_MISS);
        pram_01.put("P_OUTTIME_MISS", hrattendance.OUTTIME_MISS);
        pram_01.put("P_MORE_OT_HR", hrattendance.MORE_OT_HR);
        pram_01.put("P_LESS_OT_HR", hrattendance.LESS_OT_HR);
        pram_01.put("P_INTIME_BETWEEN_MIN_START", hrattendance.INTIME_BETWEEN_MIN_START);

        pram_01.put("P_INTIME_BETWEEN_MIN_END", hrattendance.INTIME_BETWEEN_MIN_END);
        pram_01.put("P_OUTTIME_BETWEEN_MIN_START", hrattendance.OUTTIME_BETWEEN_MIN_START);
        pram_01.put("P_OUTTIME_BETWEEN_MIN_END", hrattendance.OUTTIME_BETWEEN_MIN_END);
        
        pram_01.put("P_SHOW_OT", hrattendance.SHOW_OT);
       pram_01.put("P_SHOW_OTH_OT", hrattendance.SHOW_OTH_OT);
   

        List result01 = spRepo.callFunctionForList("FG_HR1059_ATTN_REGISTER", pram_01);

      //  getOtStatus(result01);

        return result01;
    }
   
}
