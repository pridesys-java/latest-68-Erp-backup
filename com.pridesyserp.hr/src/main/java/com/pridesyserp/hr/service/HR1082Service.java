/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1082Dao;
import com.pridesyserp.hr.dto.HrConfigDto;
//import com.pridesyserp.hr.jpa.entity.HrConfig;
import com.pridesyserp.hr.jpa.entity.HrConfig;
import com.pridesyserp.hr.jpa.repo.HrConfigRepo;
//import com.pridesyserp.hr.jpa.repo.HrConfigRepo;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1082 Configuration
 */
@Service
public class HR1082Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrConfigRepo masterRepo;
    
    @Autowired
    HR1082Dao dao;

    @Transactional
    public HrConfig saveConfig(HrConfig master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
        master=modelService.save(masterRepo, master);
        return master;
    }
    
     @Transactional
    public HrConfigDto saveConfigData(HrConfigDto data) {

        data.SS_CREATOR = auth.getUserNo();
        data.SS_OG_NO = auth.getCompanyNo();
        data.SS_MODIFIER = auth.getUserNo();
        data.COMPANY_NO = auth.getCompanyNo();
        data.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss",   Locale.getDefault()).format(new Date());
        
        data = dao.saveConig(data);
        return data;
    }
    
    public List<HrConfigDto> SaveEmpType(List<HrConfigDto> masterList) {

        for (HrConfigDto hrConfigDto : masterList) {
            dao.updateEmpType(hrConfigDto);

        }

        return masterList;

    }
   
}
