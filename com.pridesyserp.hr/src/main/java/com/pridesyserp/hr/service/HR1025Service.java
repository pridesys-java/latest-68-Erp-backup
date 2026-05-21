/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1025Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.jpa.repo.HrAttendanceRepo;
import com.pridesyserp.hr.jpa.repo.HrMovementRepo;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1025Service {
    
    @Autowired
    AuthService auth;
    @Autowired
    HrAttendanceRepo masterRepo;
    @Autowired
    HrMovementRepo dtlRepo;

     @Autowired
    SpRepo spRepo;
    @Autowired
    ModelService modelService;
    
         @Autowired
         HR1025Dao dao;

    @Transactional
    public HrAttendance save(HrAttendance master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterRepo, master);
        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);

        }
        return master;
    }
    
    @Transactional
    public boolean delete(Long attndNo) {
        dtlRepo.delete(attndNo);
        masterRepo.deleteById(attndNo);
        return true;
        //ATND_NO
    }
    
    @Transactional
    public Map procPreQuery(HrAttendance master) {
        
        Map result = dao.procPreQuery(master);
        
        return result;
    }
}
