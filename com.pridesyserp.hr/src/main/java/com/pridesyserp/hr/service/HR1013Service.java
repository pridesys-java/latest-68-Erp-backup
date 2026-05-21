/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1013Dao;

import com.pridesyserp.hr.dto.HR1013Dto;
import com.pridesyserp.hr.jpa.entity.HrLeaveattach;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;


import com.pridesyserp.hr.jpa.repo.HrLeaveattachRepo;
import com.pridesyserp.hr.jpa.repo.HrLeavetranRepo;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 *HR_1013 Leave Application
 */
@Service
public class HR1013Service {
    
 @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrLeavetranRepo masterRepo;
    
    
    @Autowired
    HrLeaveattachRepo leaveattachRepo;
    
    @Autowired
    SpRepo spRepo;
    
    @Autowired
    HR1013Dao dao;

    @Transactional
    public HrLeavetran saveLeaveTran(HrLeavetran master) {
      modelService.bindAccessInfoWithNoWhenInsert(master);
        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        } else {
            if(master.SQL_STATE == Model.SQL_STATE_INSERT){
                try{
                    master.STATUS_NO =0D;
                    master.NEXT_STATUS_NO = masterRepo.appProcessTypeNo(master.EMP_NO);
                    master.STATUS = "W";
                } catch(Exception statusEx){
                    master.STATUS_NO =0D;
                    master.STATUS = "W";
                    master.NEXT_STATUS_NO = 1D;
                }
            }
            master = modelService.save(masterRepo, master);
        }
        return master;
    }
    @Transactional
    public boolean delete(Long leaveTranNo) {
     
        masterRepo.deleteById(leaveTranNo);
        return true;
        //LEAVETRAN_NO
    }
    
    @Transactional
    public boolean deleteApproval(Long leaveTranNo) {
        masterRepo.deleteApproval(leaveTranNo);
        masterRepo.deleteById(leaveTranNo);
        return true;
        //LEAVETRAN_NO
    }
    
    
    @Transactional
    public HR1013Dto saveLeaveTran(HR1013Dto data) {

          data.SS_CREATOR = auth.getUserNo();
          data.SS_OG_NO = auth.getCompanyNo();
          data.SS_MODIFIER = auth.getUserNo();
          data.COMPANY_NO = auth.getCompanyNo();
          data.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
          data.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
          if (data.SQL_STATE != KEY.SQL_DELETE) {

              data = dao.saveLeaveTran(data);
          }

          return data;
    }
    

    @Transactional
    public HrLeaveattach saveLeaveAttach(HrLeaveattach master) {
             
        modelService.bindAccessInfoWithNoWhenInsert(master);
        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        } else {
            master = modelService.save(leaveattachRepo, master);
        }

        return master;
    }
    
    @Transactional
    public Map periodBalance(HR1013Dto data) {
//       for (HR1013Dto hr1013Dto : data){
//           try{

                Map result = dao.periodBalance(data);
                
//           } catch(Exception e) {
//               
//           }
//           
//       }
        return result;

    } 
    
//    @Transactional
//    public Map periodBalance(Long leaveNo, Long empNo, Date startPeriodDate,
//            Date endPeriodDate) {
//        
//        Map result = dao.periodBalance(leaveNo, empNo, startPeriodDate, endPeriodDate);
//        return result;
//    }
}
