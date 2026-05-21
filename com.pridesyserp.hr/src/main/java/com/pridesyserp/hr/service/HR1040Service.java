/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1040Dao;
import com.pridesyserp.hr.dto.Hr1040Dto;
import com.pridesyserp.hr.jpa.entity.HrFaultletterType;
import com.pridesyserp.hr.jpa.entity.HrFaultmanagement;
import com.pridesyserp.hr.jpa.repo.BmLetterRepo;
import com.pridesyserp.hr.jpa.repo.HrFaultletterTypeRepo;
import com.pridesyserp.hr.jpa.repo.HrFaultmanagementRepo;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1040 Warning
 */
@Service
public class HR1040Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrFaultmanagementRepo masterRepo;

    @Autowired
    HrFaultletterTypeRepo dtlRepo;
    
      @Autowired
      BmLetterRepo bmLetterRepo;

    @Autowired
    ModelService modelService;

      @Autowired
    HR1040Dao dao;

   
     @Transactional
    public List<HrFaultmanagement> save(List<HrFaultmanagement> masterList) {
    
        return modelService.saveDtls(masterRepo, masterList);
    }
   

     @Transactional
    public List<Hr1040Dto> saveFaultManagementOk(List<Hr1040Dto> dataList) {

        List<Hr1040Dto> resultdata = new ArrayList<>();

        for (Hr1040Dto datalist : dataList) {
         datalist.SS_CREATOR = auth.getUserNo();
        datalist.SS_OG_NO = auth.getCompanyNo();
        datalist.SS_MODIFIER = auth.getUserNo();
        datalist.COMPANY_NO = auth.getCompanyNo();
          datalist.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss",   Locale.getDefault()).format(new Date());
        datalist.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss",   Locale.getDefault()).format(new Date());
       
         Hr1040Dto dto=dao.saveFaultManagement(datalist);
         if (dto.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(dto);
            }
         
        }
        return resultdata;
    }
    
    @Transactional
    public boolean delete(Long faultManagementNo,Long letterNo) {
        bmLetterRepo.delete(letterNo);
        masterRepo.deleteById(faultManagementNo);
        return true;
        //LETTER_NO
        //FAULTMANAGEMENT_NO
    }
    
     @Transactional
    public List<HrFaultletterType> saveLetterType(List<HrFaultletterType> masterList) {

        return modelService.saveDtls(dtlRepo, masterList);
    }
   
}