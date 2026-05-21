/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1166Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendanceLockDtl;
import com.pridesyserp.hr.jpa.entity.HrAttendanceLockMst;
import com.pridesyserp.hr.jpa.entity.HrPensionSalary;
import com.pridesyserp.hr.jpa.repo.HrAttendanceLockDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrAttendanceLockMstRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HR1166Service {
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    HR1166Dao dao;
    
    @Autowired
    HrAttendanceLockMstRepo masterRepo;
    
    @Autowired
    HrAttendanceLockDtlRepo masterRepo2;
    
    @Transactional
    public HrAttendanceLockMst save(HrAttendanceLockMst data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(masterRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(masterRepo, data);
        }
        if (!data.HrAttendanceLockDtl.isEmpty() && data.HrAttendanceLockDtl.size()>0){
            data.HrAttendanceLockDtl = modelService.saveDtls(masterRepo2,data,data.HrAttendanceLockDtl);
        }

        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
             masterRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
   @Transactional
    public boolean delete(HrAttendanceLockMst data) {
        dao.deleteByData(data);
        return true;
    }
    
    @Transactional
    public List<HrAttendanceLockDtl> delete2(List<HrAttendanceLockDtl> data) {

           try{
                data.forEach(
                        e ->{
                         dao.deleteByDtlData(e);
                        } );
           } catch(Exception e) {
               
           }
           
        return data;

    }
    
}
