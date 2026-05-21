/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrLeaveRegister;
import com.pridesyserp.hr.jpa.repo.HrLeaveRegisterDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrLeaveRegisterRepo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HR1225Service {
    
    @Autowired
    ModelService modelService;
    
        
    @Autowired
    HrLeaveRegisterRepo masterRepo;

    @Autowired
    HrLeaveRegisterDtlRepo dtlRepo;
    
    @Transactional
    public HrLeaveRegister save(HrLeaveRegister data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(masterRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(masterRepo, data);
        }
//        if (data.HrLeaveRegisterDtl != null) {
//            data.HrLeaveRegisterDtl = modelService.saveDtls(dtlRepo, data, data.HrLeaveRegisterDtl);
//        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
//    @Transactional
//    public boolean delete(HrLeaveRegister data) {
//        dao.deleteByData(data);
//        return true;
//    }
//    
//    @Transactional
//    public boolean delete2(HrLeaveRegisterDtl data) {
//        dao.deleteByDtlData(data);
//        return true;
//    }
    
}
