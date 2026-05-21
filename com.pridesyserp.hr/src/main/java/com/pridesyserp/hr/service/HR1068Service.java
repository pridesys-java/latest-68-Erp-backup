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
import com.pridesyserp.hr.jpa.entity.HrFaultmanagement;
import com.pridesyserp.hr.jpa.repo.BmLetterRepo;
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
 * HR_1068 Dismissal/Termination
 */
@Service
public class HR1068Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrFaultmanagementRepo masterRepo;
    @Autowired
    BmLetterRepo bmLetterRepo;
    @Autowired
    ModelService modelService;
    @Autowired
    HR1040Dao dao;

    @Transactional
    public List<HrFaultmanagement> saveFaultManagement(List<HrFaultmanagement> masterList) {

        return modelService.saveDtls(masterRepo, masterList);
    }

    @Transactional
    public boolean delete(Long faultManagementNo, Long bmLetterNo) {
        bmLetterRepo.delete(bmLetterNo);
        masterRepo.deleteById(faultManagementNo);
        return true;
        //FAULTMANAGEMENT_NO
    }

    @Transactional
    public List<Hr1040Dto> saveFaultManagementOk(List<Hr1040Dto> masterList) {

        List<Hr1040Dto> resultdata = new ArrayList<>();

        for (Hr1040Dto data : masterList) {
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new Date());
            data.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new Date());

            Hr1040Dto dto = dao.saveFaultManagement(data);
            if (dto.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(dto);
            }

        }
        return resultdata;
    }
}
