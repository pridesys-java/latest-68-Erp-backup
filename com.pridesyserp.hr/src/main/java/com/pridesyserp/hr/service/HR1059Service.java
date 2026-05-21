/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1059Dao;
import com.pridesyserp.hr.dto.HR1059Dto;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.jpa.repo.HrAttendanceRepo;
import com.pridesyserp.hr.jpa.repo.HrMovementRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * Manual Attendance Register ( HR_1059)
 */
@Service
public class HR1059Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrAttendanceRepo masterRepo;

    @Autowired
    HrMovementRepo dtlRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    SpRepo spRepo;
    
      @Autowired
      HR1059Dao dao;

    @Transactional
    public List<HrAttendance> saveAttendence(List<HrAttendance> masterList) {

        return modelService.saveDtls(masterRepo, masterList);
    }

    @Transactional
    public boolean delete(Long attndNo) {
        dtlRepo.delete(attndNo);
        masterRepo.deleteById(attndNo);
        return true;
        //ATND_NO
    }
    
   
    
   
    @Transactional
    public HrAttendance saveAttendanceCorrection(HrAttendance master) {
        
        master=dao.saveAttendanceCorrection(master);
       
        return master;
    }

    //need
    @Transactional
    public List getOtStatus(HrAttendance hrattendance) {

        List result = dao.getOtStatus(hrattendance);

        return result;
    }

      
    public List<HR1059Dto> saveAttndenceRp(List<HR1059Dto> dataList) {

        for (HR1059Dto hrattendanceDto : dataList) {
            dao.saveAttndenceRp(hrattendanceDto);

        }

        return dataList;

    }

}
