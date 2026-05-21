/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1020Dao;
import com.pridesyserp.hr.jpa.entity.HrJobtitle;
import com.pridesyserp.hr.jpa.repo.HrJobtitleGradeRepo;
import com.pridesyserp.hr.jpa.repo.HrJobtitleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1020 loan /Advance
 */
@Service
public class HR1020Service {

    @Autowired
    AuthService auth;
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    HrJobtitleRepo masterRepo;

    @Autowired
    HrJobtitleGradeRepo dtlRepo;

    @Autowired
    SpRepo spRepo;

    @Autowired
    HR1020Dao dao;

    @Autowired
    KeyDao keyDao;

//    @Transactional
    public HrJobtitle saveJobtitle(HrJobtitle data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(masterRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(masterRepo, data);
        }
        
        Long jobTitleNo = data.JOBTITLE_NO;
        Long companyNo = data.COMPANY_NO!=null? data.COMPANY_NO:auth.getCompanyNo();
        
        if (data.hrJobtitleGrade != null) {
            data.hrJobtitleGrade.forEach(
                    jg -> {
                        if(jg.SQL_STATE == Model.SQL_STATE_INSERT ){
                            jg.COMPANY_NO = companyNo;
                            jg.JOBTITLE_NO = jobTitleNo;
                            jg.SS_CREATOR = auth.getEmpNo();
                            dao.saveHrJobtitleGrade(jg);
                           }
                        else if (jg.SQL_STATE == Model.SQL_STATE_UPDATE ){
                            jg.SS_MODIFIER = auth.getEmpNo();
                            jg.JOBTITLE_NO = jobTitleNo;
                            jg.COMPANY_NO = companyNo;
                            dao.updateHrJobtitleGrade(jg);
                        
                        }
                    }
            );
        }

        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            dao.deleteByData(data);
        }
        return data;
    }

    @Transactional
    public boolean delete(HrJobtitle data) {
        dao.deleteByData(data);
        return true;
    }

    //#API_SECTION#
}
