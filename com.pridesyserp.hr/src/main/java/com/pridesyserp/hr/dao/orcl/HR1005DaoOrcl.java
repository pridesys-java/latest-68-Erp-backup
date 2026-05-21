/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1005Dao;
import com.pridesyserp.hr.jpa.entity.HrSchedulepol;
import com.pridesyserp.hr.jpa.repo.HrSchedulepolRepo;
import java.sql.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1005 Roster Process
 */
@Repository
public class HR1005DaoOrcl implements HR1005Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrSchedulepolRepo masterRepo;

    @Autowired
    public HR1005DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    //not used
    public void processTransfer(HrSchedulepol hrSchedulepol) {

        Map<String, Object> pram_01 = new HashMap();

        pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
        pram_01.put("G_USER_NO", auth.getUserNo());

        spRepo.callProcedure("P_ATTNSCHEDULEPROC", pram_01);

    }

    @Override
    public List<HrSchedulepol> rosterCreateManually(List<HrSchedulepol> master) {
        Date V_DATE = null;
        HrSchedulepol schedulePol = master.size() > 0 ? master.get(0) : null;
        if (schedulePol == null) {
            return null;
        }
        if (schedulePol.ROSTER_SHIFT_NO != null && schedulePol.ST_DATE != null) {
            V_DATE = schedulePol.ST_DATE;
            for (; V_DATE.compareTo(schedulePol.END_DATE) <= 0; V_DATE = addOneDay(V_DATE)) {
                for (HrSchedulepol data : master) {
                    data.SHIFT_NO = data.ROSTER_SHIFT_NO;
                    data.SQL_STATE = 1l;
                    data.SCHDPOL_NO = null;
                    //Start QUERY1
                    Map<String, Object> pram_01 = new HashMap();
                    pram_01.put("P_EMP_NO", data.EMP_NO);
                    pram_01.put("P_DATE", V_DATE);
                    pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
                    pram_01.put("G_USER_NO", auth.getUserNo());

                    //Function 2
                    Long count = spRepo.callFunctionNumber("FG_HR_COMM_CNT_EMP_SCHEDULEPOL", pram_01).longValue();

                    data.Count = count;
                    Map<String, Object> pram_02 = new HashMap();
                    pram_02.put("P_EMP_NO", data.EMP_NO);
                    pram_02.put("P_END_DATE", data.END_DATE);
                    pram_02.put("G_COMPANY_NO", auth.getCompanyNo());
                    pram_02.put("G_USER_NO", auth.getUserNo());

                    Map result02 = spRepo.callFunctionMap("FG_HR_COMM_EMP", pram_02);
                    // System.out.println(rList.get(0));
                    if (data.Count == 0) {
                        if (schedulePol.SYNC_OFF_DAY == 0) {
                            data.SCHEDULE_DATE = V_DATE;
                            data.ACTIVE_STATE = schedulePol.OFF_DAY;
                            modelService.bindAccessInfoWithNoWhenInsert(data);
                            data = modelService.save(masterRepo, data);
                        } else {
                            LocalDate localDate = new java.util.Date(V_DATE.getTime()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                            try{
                            data.ACTIVE_STATE = localDate.getDayOfWeek().getValue() + 1 == ParserUtils.getLong(result02, "SCH_OFF_DAY_NO").intValue() ? 0l : 1l;
                            } catch (Exception e){
                                throw AppEx.get(AppEx.FAILED, "Off Day not declared in Personnel Information");
                            }
                                data.SCHEDULE_DATE = V_DATE;
                            modelService.bindAccessInfoWithNoWhenInsert(data);
                            data = modelService.save(masterRepo, data);
                        }
                        data.STATUS = "Done";
                    } else {
                        data.STATUS = "Already Exist!";
                    }
                }
            }
        }
        return master;
    }
    
     @Override
    public HrSchedulepol syncHoliday(HrSchedulepol data) {
       
           
            Map<String, Object> pram_01 = new LinkedHashMap();
            pram_01.put("P_DATE", data.SCHEDULE_DATE);
            pram_01.put("G_COMPANY_NO", data.COMPANY_NO);
            pram_01.put("G_USER_NO", data.EMP_NO);

            Map result01 = spRepo.callFunctionMap("FG_HR1005_CALENDAR_HOLIDAY", pram_01);
            if (ParserUtils.getString(result01, "-1") != null && data.ACTIVE_STATE == 1) {
                data.ACTIVE_STATE = -1l;
            }
        
        return data;
    }
    
    @Override
      public HrSchedulepol processAutomatically(HrSchedulepol data) {

        Map<String, Object> pram_01 = new HashMap();
        pram_01.put("P_STARTDATE", data.ST_DATE);
        pram_01.put("P_ENDDATE", data.END_DATE);
        pram_01.put("P_HOLIDAY", data.INCLUDING_HOLIDAY);
        pram_01.put("P_WEEKEND", data.INCLUDING_WEEKEND);
        pram_01.put("P_COMPANY_NO", auth.getCompanyNo());
        pram_01.put("P_EMP_NO", null);
        pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
        pram_01.put("G_USER_NO", auth.getUserNo());
        spRepo.callProcedure("PS_HR_COMM_ATTNSCHEDULEPROC", pram_01);

        return data;
    }
       @Override
      public HrSchedulepol createSchedule(HrSchedulepol master) {

        Date V_DATE = master.ST_DATE;
        for (; V_DATE.compareTo(master.END_DATE) <= 0; V_DATE = addOneDay(V_DATE)) {
            Map<String, Object> pram_01 = new HashMap();
            pram_01.put("P_EMP_NO", master.EMP_NO);
            pram_01.put("P_SHIFT_NO", master.SHIFT_NO);
            pram_01.put("P_ST_DATE", V_DATE);
            pram_01.put("G_COMPANY_NO", auth.getCompanyNo());
            pram_01.put("G_USER_NO", auth.getUserNo());

            Long func1 = spRepo.callFunctionNumber("FG_HR_1062_SCHEDULEPOL_COUNT", pram_01).longValue();

            Map<String, Object> pram_02 = new HashMap();
            pram_02.put("P_DATE", V_DATE);
            pram_02.put("G_COMPANY_NO", auth.getCompanyNo());
            pram_02.put("G_USER_NO", auth.getUserNo());
            Map func2 = spRepo.callFunctionMap("FG_BM_COMM_CALENDAR_LIST", pram_02);

            if (master.OFF_DAY_ID != null) {
                String s = getDayShortName(V_DATE);
                master.ACTIVE_STATE = getDayShortName(V_DATE).equals(master.OFF_DAY_ID) ? 0l : 1l;
            }
            if (ParserUtils.getString(func2, "DD_STATUS") != null) {
                if (ParserUtils.getString(func2, "DD_STATUS").equals("H")) {
                    master.ACTIVE_STATE = -1l;
                }
            }

            if (func1 == 0) {
                master.SQL_STATE = 1l;
                master.SCHDPOL_NO = null;
                master.SCHEDULE_DATE = V_DATE;
                modelService.bindAccessInfoWithNoWhenInsert(master);
                master = modelService.save(masterRepo, master);
            }
        }
        return master;
    }
//Date ++

    private Date addOneDay(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.DATE, 1);  // number of days to add
        java.util.Date d = c.getTime();
        return new java.sql.Date(d.getTime());
    }
    private String getDayShortName(Date date) {
        return new java.util.Date(date.getTime()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
                .getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.US).toUpperCase();
    }

   
}
