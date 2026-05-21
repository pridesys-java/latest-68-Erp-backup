/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1179Dao;
import com.pridesyserp.hr.jpa.entity.HrElementException;
import com.pridesyserp.hr.jpa.repo.HrAttendanceRepo;
import com.pridesyserp.hr.jpa.repo.HrElementExceptionRepo;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asif Ahmed on April 07, 2022
 */
@Service
public class HR1179Service {

    @Autowired
    AuthService auth;

    @Autowired
    HrAttendanceRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    HrElementExceptionRepo hrElementExceptionRepo;

    @Autowired
    HR1179Dao dao;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public List<HrElementException> saveElementException(List<HrElementException> masterList) {

//        if (master.SQL_STATE == 1) {
//            modelService.bindAccessInfoWithNoWhenInsert(master);
//            master.COMPANY_NO = auth.getCompanyNo();
//            master.ELEMENT_EXCEPTION_ID = keyDao.getId(master.pickTableName(), "PRL_APP_ID", master.pickNo(), null, null, null);
//            master = modelService.save(hrElementExceptionRepo, master);
//        } else if (master.SQL_STATE == 2) {
//            master = modelService.save(hrElementExceptionRepo, master);
//        }
//        return master;

        return modelService.saveDtls(hrElementExceptionRepo, masterList);
    }

    @Transactional
    public boolean deletePrl(Long ELEMENT_EXCEPTION_NO) {
        hrElementExceptionRepo.deleteById(ELEMENT_EXCEPTION_NO);
        return true;
    }

}
