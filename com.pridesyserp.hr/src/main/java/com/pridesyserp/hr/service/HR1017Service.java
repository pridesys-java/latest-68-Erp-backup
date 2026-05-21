/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.google.gson.Gson;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.RedisService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1017Dao;
import com.pridesyserp.hr.dao.HRSalaryDao;
import com.pridesyserp.hr.dto.HR1017Dto;
import com.pridesyserp.hr.dto.HRSalaryDto;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * Salary Process
 */
@Service
public class HR1017Service {
    
    private static final Logger logger = LoggerFactory.getLogger(HR1017Service.class);

    @Autowired
    AuthService auth;

    @Autowired
    SpRepo spRepo;

    @Autowired
    HR1017Dao dao;
    
    @Autowired
    HRSalaryDao salaryDao;
    
    @Autowired
    RedisService redisService;
    
    public Map<String, Object> getSalaryProcessSts(long COMPANY_NO) {
        Map<String, Object> sts = new HashMap<>();
        
        List<Object> sList = redisService.getRange(COMPANY_NO + KEY.REDIS.SUCCESS_LIST_EXT);
        if( sList == null ) sList = new ArrayList<>();
        
        List<Object> fList = redisService.getRange(COMPANY_NO + KEY.REDIS.FAILED_LIST_EXT);
        if( fList == null ) fList = new ArrayList<>();
        
        int isProcessing = ParserUtils.toInt(redisService.get(COMPANY_NO + KEY.REDIS.PROCESS_FLAG_EXT));
        
        sts.put("TOTAL", redisService.get(COMPANY_NO + KEY.REDIS.TOTAL_COUNT_EXT));
        sts.put("SUCCESS_COUNT", sList.size() );
        sts.put("FAILED_LIST", fList);
        sts.put("FAILED_COUNT", fList.size() );
        sts.put("START_TIME", redisService.get(COMPANY_NO + KEY.REDIS.START_TIME_EXT));
        sts.put("END_TIME", redisService.get(COMPANY_NO + KEY.REDIS.END_TIME_EXT));
        sts.put("IS_PROCESSING", isProcessing);
        
        return sts;
    }
    
    public String stopSalaryProcess(long COMPANY_NO) {
        
        try{
            redisService.delKey(COMPANY_NO + KEY.REDIS.SUCCESS_LIST_EXT);
            redisService.delKey(COMPANY_NO + KEY.REDIS.FAILED_LIST_EXT);
            redisService.delKey(COMPANY_NO + KEY.REDIS.PENDING_EXT);
            redisService.delKey(COMPANY_NO + KEY.REDIS.TOTAL_COUNT_EXT);
            redisService.delKey(COMPANY_NO + KEY.REDIS.START_TIME_EXT);
            redisService.delKey(COMPANY_NO + KEY.REDIS.END_TIME_EXT);
            redisService.delKey(COMPANY_NO + KEY.REDIS.PROCESS_FLAG_EXT);
            redisService.delKey(COMPANY_NO + KEY.REDIS.PROCESS_FLAG_EXT);
            return "OK";
            
        } catch(Exception ex){
           return ex.getMessage(); 
        }
        
    }

    public List<HRSalaryDto> saveSalary(List<HRSalaryDto> dataList) throws Exception{
        
//        long COMPANY_NO = masterList.get(0).COMPANY_NO;
//        Object flagObj = redisService.get( COMPANY_NO + KEY.REDIS.PROCESS_FLAG_EXT);
//        int processFlag = ParserUtils.toInt(flagObj);
//        if( flagObj != null && processFlag == 1 ){
//            throw new Exception("Salary process is already in-progress");
//        }
//        
//        
//        Long userNo = auth.getUserNo();
//        Long companyNo = auth.getCompanyNo();
//        Long empNo = auth.getEmpNo();
//        String userType = auth.getUserType();
//        
//        
//        String keyPending = COMPANY_NO + KEY.REDIS.PENDING_EXT;
//        redisService.delKey(keyPending);
//        redisService.delKey(COMPANY_NO + KEY.REDIS.SUCCESS_LIST_EXT);
//        redisService.delKey(COMPANY_NO + KEY.REDIS.FAILED_LIST_EXT);
//        redisService.delKey(COMPANY_NO + KEY.REDIS.PROCESS_FLAG_EXT);
//
//        redisService.set(COMPANY_NO + KEY.REDIS.START_TIME_EXT, Calendar.getInstance().getTimeInMillis()+"");
//        redisService.set(COMPANY_NO + KEY.REDIS.TOTAL_COUNT_EXT, masterList.size()+"");
//        redisService.set(COMPANY_NO + KEY.REDIS.PROCESS_FLAG_EXT, "1");
                    
        for (HRSalaryDto data : dataList) {
            try{
             Map result = salaryDao.saveSalaryProcess(data);
             data.P_OUT_CODE = result.get("P_OUT_CODE").toString();
             data.P_OUT_MSG = result.get("P_OUT_MSG").toString();
             data.P_OUT_TASK_NAME = result.get("P_OUT_TASK_NAME").toString();
             data.P_CTRL_PROCESS_START_TIME = result.get("P_CTRL_PROCESS_START_TIME").toString();
  
//                HRSalaryDto salaryData = new HRSalaryDto();
                
//                salaryData.COMPANY_NO = data.COMPANY_NO;
//                salaryData.EMP_NO = data.EMP_NO;
//                salaryData.START_DATE = data.START_DATE;
//                salaryData.END_DATE = data.END_DATE;
//                salaryData.OT_EXCLUDE = data.OT_EXCLUDE;
//                salaryData.DESCR = data.DESCR;
//                
//                salaryData.G_COMPANY_NO = companyNo;
//                salaryData.G_EMP_NO = empNo;
//                salaryData.G_USER_TYPE = userType;
//                salaryData.G_USER_NO = userNo;
//                
//                
//                
//                String json = new Gson().toJson(salaryData);
//                redisService.leftPush(keyPending, json);
                
            } catch(Exception ex){
                logger.error(ex.getMessage());
            }
            
        }
//        this.processSalaryFromRedis(keyPending);
//        
        return dataList;
          
    }
    
    
    private void processSalaryFromRedis(final String key){
        final List<Object> empList = redisService.getRange(key, 0, 1500);
        redisService.leftTrim(key, 1500+1, -1);
        
        for( Object obj: empList ){
            
            try{
                final HRSalaryDto data = new Gson().fromJson(obj.toString(), HRSalaryDto.class);
                salaryDao.saveSalaryProcess(data);
            } catch(Exception ex){
                logger.error(ex.getMessage());
            }
            
        }
        
        if( empList.size() > 0 ){
            this.processSalaryFromRedis(key);
        }
    }
    
    
    /*public List<HR1017Dto> saveSalary(List<HR1017Dto> masterList) {
        for (HR1017Dto data : masterList) {
           // this.saveSalaryProcess(data);
             data = dao.saveSalaryProcess(data);
             try{Thread.sleep(99);} catch(Exception e){}
        }
        return masterList;
    }*/
    
   

//    public List<HR1017Dto> saveSalaryThread(List<HR1017Dto> masterList) {
//        List<Thread> tlist=new ArrayList<>();
//        for (HR1017Dto item:masterList) {
//            Thread t = new PrecessThread(item,this);
//            tlist.add(t);
//            t.start();
//        }
//       
//        for (Thread thread : tlist) {
//            try {
//                thread.join();
//            } catch (InterruptedException ex) {
//                Logger.getLogger(HR1017Service.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
//        return masterList;
//    }
  

    public List<HR1017Dto> removeSalaryProcess(List<HR1017Dto> masterList) {
        for (HR1017Dto data : masterList) {
            //this.removeSalaryProcess(data);
            dao.removeSalary(data);
        }
        return masterList;

    }
    

    public HR1017Dto saveSalary(HR1017Dto salaryData) {
        Long starTime=Calendar.getInstance().getTimeInMillis();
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
            param.put("p_ss_creator", auth.getUserNo());
            param.put("p_ss_created_on", todayStr);
            param.put("p_ss_og_no", auth.getCompanyNo());

            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());
            spRepo.callProcedure("K_HR_PAYROLL", "P_PROCESS_SALARY", param);
            Long endTime=Calendar.getInstance().getTimeInMillis();
            salaryData.STATUS=1L;
            salaryData.MSG="Success";
            salaryData.PROCESS_TIME=endTime-starTime;

        }
        catch(Exception exception){
            Long endTime=Calendar.getInstance().getTimeInMillis();
            salaryData.STATUS=0L;
            salaryData.MSG=exception.getMessage();
            salaryData.PROCESS_TIME=endTime-starTime;
        }
       

        return salaryData;

    }
}
  
    




class PrecessThread extends Thread {

    private HR1017Dto item;
    private HR1017Service service;

    public PrecessThread(HR1017Dto item, HR1017Service service) {
        this.item = item;
        this.service = service;
    }

    public void run() {
        service.saveSalary(item);
    }
    
    
}