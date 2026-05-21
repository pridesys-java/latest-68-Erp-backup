/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1104Dao;
import com.pridesyserp.hr.jpa.entity.HrProcessHead;
import com.pridesyserp.hr.jpa.repo.HrProcessHeadRepo;
import com.pridesyserp.hr.jpa.repo.HrSalaryHeadRepo;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * Salary Provision & Payment(HR_1104)
 */
@Service
public class HR1104Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrProcessHeadRepo masterRepo;

    @Autowired
    HrSalaryHeadRepo dtlRepo;

    @Autowired
    SpRepo spRepo;
    
      @Autowired
      HR1104Dao dao;

    @Transactional
    public HrProcessHead save(HrProcessHead master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterRepo, master);
        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    @Transactional
    public boolean delete(Long processNo) {
        dtlRepo.delete(processNo);
        masterRepo.deleteById(processNo);
        return true;
        //PROCESS_NO
    }

    //need
       @Transactional
    public Map processeffectedEmp(HrProcessHead master) {

        Map result = dao.processeffectedEmp(master);

        return result;

    }
    //need
    @Transactional
    public Map saveProvPostVoucher(HrProcessHead master) {
        Map result = dao.saveProvPostVoucher(master);

        return result;

    }
    
     //nees 
     @Transactional
    public Map savePayPostVoucher(HrProcessHead master) {

        Map result = dao.savePayPostVoucher(master);
       
        return result;

    }

}
