/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1042Dao;
import com.pridesyserp.hr.dto.Hr1040Dto;
import com.pridesyserp.hr.jpa.entity.HrFaultmanagement;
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
 * Increment Held-HR_1041
 */
@Service
public class HR1041Service {
    
@Autowired
    AuthService auth;
    @Autowired
    HrFaultmanagementRepo masterRepo;

    @Autowired
    ModelService modelService;
    
    @Autowired
    HR1042Dao dao;


    @Transactional
    public List<HrFaultmanagement> saveFaultManagement(List<HrFaultmanagement> masterList) {

        return modelService.saveDtls(masterRepo, masterList);

    }
      @Transactional
    public List<Hr1040Dto> saveFaultManagementOk(List<Hr1040Dto> masterList) {

        List<Hr1040Dto> resultdata = new ArrayList<>();

        for (Hr1040Dto datalist : masterList) {
            datalist.SS_CREATOR = auth.getUserNo();
            datalist.SS_OG_NO = auth.getCompanyNo();
            datalist.SS_MODIFIER = auth.getUserNo();
            datalist.COMPANY_NO = auth.getCompanyNo();
            datalist.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new Date());
            datalist.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new Date());
            
            Hr1040Dto dto = dao.saveFaultManagement(datalist);
            if (dto.SQL_STATE != KEY.SQL_DELETE) {
               // datalist.SQL_STATE=2L;
                resultdata.add(dto);
            }

        }
        return resultdata;
    }
   
}
