/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.google.gson.JsonObject;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.User;
import com.pridesyserp.core.service.RedisService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1017Dao;
import com.pridesyserp.hr.dto.HR1017Dto;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * Salary Process
 */
@Repository
public class HR1017DaoOrcl implements HR1017Dao {
    private static final Logger logger = LoggerFactory.getLogger(HR1017DaoOrcl.class);

    private final NamedParameterJdbcTemplate db;    
    
    @Autowired
    SpRepo spRepo;
    
    @Autowired
    RedisService redisService;

    @Autowired
    public HR1017DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    @Async("erpCoreAsync")
    @Transactional
    public HR1017Dto saveSalaryProcess(final HR1017Dto salaryData, final User user) {
        Long starTime=Calendar.getInstance().getTimeInMillis();
        
        int processFlag = ParserUtils.toInt(redisService.get(salaryData.COMPANY_NO + KEY.REDIS.PROCESS_FLAG_EXT));
        
        if( processFlag == 1 ){
        
            try{
                Map<String, Object> param = new HashMap();
                DateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss");
                String todayStr = dateFormat.format(Calendar.getInstance().getTime());
                param.put("p_emp_no", salaryData.EMP_NO);
                param.put("p_start_date", salaryData.START_DATE);
                param.put("p_end_date", salaryData.END_DATE);
                param.put("p_exclude_ot", salaryData.OT_EXCLUDE);
                param.put("p_descr", salaryData.DESCR);
                param.put("p_tran_date", new Date(Calendar.getInstance().getTimeInMillis()));
                param.put("p_ss_creator", user.getUSER_NO());
                param.put("p_ss_created_on", todayStr);
                param.put("p_ss_og_no", user.getCOMPANY_NO());

                param.put("G_COMPANY_NO", user.getCOMPANY_NO());
                param.put("G_USER_NO", user.getUSER_NO());
                param.put("G_USER_TYPE", user.getUSER_TYPE());
                param.put("G_EMP_NO", user.getEMP_NO());

                spRepo.callProcedure("K_HR_PAYROLL", "P_PROCESS_SALARY", param, false);
                Long endTime=Calendar.getInstance().getTimeInMillis();
                salaryData.STATUS=1L;
                salaryData.MSG="Success";
                salaryData.PROCESS_TIME=endTime-starTime;

                processFlag = ParserUtils.toInt(redisService.get(salaryData.COMPANY_NO + KEY.REDIS.PROCESS_FLAG_EXT));
                if( processFlag == 1 ){
                    logger.info("SALARY PROCESSED: " + salaryData.EMP_NO);
                    redisService.set(salaryData.COMPANY_NO + KEY.REDIS.END_TIME_EXT, endTime+"");
                    redisService.leftPush(salaryData.COMPANY_NO + KEY.REDIS.SUCCESS_LIST_EXT, salaryData.EMP_NO+"");
                }

            } catch(Exception exception){
                Long endTime=Calendar.getInstance().getTimeInMillis();
                salaryData.STATUS=0L;
                salaryData.MSG="FAILED";
                salaryData.PROCESS_TIME=endTime-starTime;

                logger.error(exception.getMessage());
                
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("EMP_NO", salaryData.EMP_NO);
                jsonObject.addProperty("MSG", exception.getMessage());
                
                processFlag = ParserUtils.toInt(redisService.get(salaryData.COMPANY_NO + KEY.REDIS.PROCESS_FLAG_EXT));
                if( processFlag == 1 ){
                    redisService.set(salaryData.COMPANY_NO + KEY.REDIS.END_TIME_EXT, endTime+"");
                    redisService.leftPush(salaryData.COMPANY_NO + KEY.REDIS.FAILED_LIST_EXT, jsonObject.toString() );
                }
            }
        } else{
            logger.error("Salary process has been stopped");
        }

        return salaryData;

    }
    
     
    @Override
    @Transactional
    public HR1017Dto removeSalary(HR1017Dto salaryData) {
        Long starTime = Calendar.getInstance().getTimeInMillis();
        try {

            Map<String, Object> param = new HashMap();

            param.put("p_emp_no", salaryData.EMP_NO);
            param.put("p_salary_no", salaryData.SALARY_NO);
            param.put("p_start_date", salaryData.START_DATE);
            param.put("p_end_date", salaryData.END_DATE);

            spRepo.callProcedure(null, "p_process_salary_delete", param);
            Long endTime = Calendar.getInstance().getTimeInMillis();
            salaryData.STATUS = 1L;
            salaryData.MSG = "Success";
            salaryData.PROCESS_TIME = endTime - starTime;

        } catch (Exception exception) {
            Long endTime = Calendar.getInstance().getTimeInMillis();
            salaryData.STATUS = 0L;
            salaryData.MSG = exception.getMessage();
            salaryData.PROCESS_TIME = endTime - starTime;
        }
        return salaryData;
    }
}