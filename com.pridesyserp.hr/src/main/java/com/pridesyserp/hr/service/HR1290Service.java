/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1290Dao;
import com.pridesyserp.hr.dto.HR1290Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionIncrement;
import com.pridesyserp.hr.jpa.repo.HrPensionIncrementRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionIncrementSchRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionPaymentOrderRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HR1290Service {
    
    @Autowired
    AuthService auth;
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    HrPensionPaymentOrderRepo masterRepo;
    
    @Autowired
    HrPensionIncrementRepo masterRepo2;
    
    @Autowired
    HrPensionIncrementSchRepo masterRepo3;
    
    @Autowired
    SpRepo spRepo;

    @Autowired
    HR1290Dao dao;

    @Autowired
    KeyDao keyDao;
    
    @Transactional
    public HR1290Dto update(HR1290Dto data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data.SS_MODIFIER = auth.getUserNo();
            data = dao.update(data);
        }
  
       
        if (!data.HrPensionIncrementSch.isEmpty()) {
            data.HrPensionIncrementSch.forEach(
                    ld -> {
                        if (ld.SQL_STATE == Model.SQL_STATE_INSERT) {
                        modelService.bindAccessInfoWithNoWhenInsert(ld);
                        ld.COMPANY_NO = auth.getCompanyNo();
                        ld = modelService.save(masterRepo3, ld);
                        }
                        
                        if (ld.SQL_STATE == Model.SQL_STATE_UPDATE ){
                            ld.SS_MODIFIER = auth.getUserNo();
                            ld.COMPANY_NO = ld.COMPANY_NO!=null?ld.COMPANY_NO:auth.getCompanyNo();
                            dao.updateHrPensionIncrementSch(ld);
                        }
                     
                        if (ld.SQL_STATE == Model.SQL_STATE_DELETE) {
                          masterRepo3.deleteById(ld.pickNo());
                         }
                   
                    }
            );
        }
 
        return data;
    }
    
    @Transactional
    public List<HR1290Dto> pensionIncrementDel(List<HR1290Dto> data) {
       for (HR1290Dto hr1290Dto : data){
           try{
//                data.forEach(
//                        e ->{
                Map result = dao.pensionIncrementDel(hr1290Dto);
                hr1290Dto.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                hr1290Dto.P_OUT_CODE = result.get("P_OUT_MSG").toString();
//                        } );
           } catch(Exception e) {
               
           }
           
       }
        return data;

    }
    
    @Transactional
    public List<HR1290Dto> pensionIncrementProcess(List<HR1290Dto> data) {
       for (HR1290Dto hr1290Dto : data){
           try{
//                data.forEach(
//                        e ->{
                Map result = dao.pensionIncrementProcess(hr1290Dto);
                hr1290Dto.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                hr1290Dto.P_OUT_CODE = result.get("P_OUT_CODE").toString();
//                        } );
           } catch(Exception e) {
               System.out.println(e.getMessage());
           }
           
       }
        return data;

    }
        
    @Transactional
    public boolean deleteHrPensionIncrement(HrPensionIncrement data) {
        dao.deleteHrPensionIncrement(data);
        return true;
    }
        
    @Transactional
    public boolean deleteHrPensionIncrementAll(List<HrPensionIncrement> data) {
        boolean res = false;
        
        res = data.stream().anyMatch(hrPI ->  dao.deleteHrPensionIncrement(hrPI) == false);
        if(res){
            return false;
        } else
            return true;
    }
    
}
