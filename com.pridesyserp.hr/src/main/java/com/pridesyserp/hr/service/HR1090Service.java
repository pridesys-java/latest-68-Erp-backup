/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1090Dao;
import com.pridesyserp.hr.jpa.entity.HrLeavePayment;
import com.pridesyserp.hr.jpa.entity.HrLeavePaymentDtl;
import com.pridesyserp.hr.jpa.repo.HrLeavePaymentDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrLeavePaymentRepo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HR1090Service {
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    HR1090Dao dao;
    
    @Autowired
    HrLeavePaymentRepo HrLeavePaymentRepo;
        
    @Autowired
    HrLeavePaymentDtlRepo HrLeavePaymentDtlRepo;
    
    @Transactional
    public List<HrLeavePayment> saveMaster (List<HrLeavePayment> data) {
        
        for(int i=0;i<data.size();i++){
            HrLeavePayment obj = data.get(i);
//        for(HrLeavePayment obj:data){
            data.set(i, dao.processHrLeavePayment(obj));
        }
        
//     return modelService.saveDtls(HrLeavePaymentRepo, data);
     return data;
    }
    
    @Transactional
    public HrLeavePayment Save(HrLeavePayment data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(HrLeavePaymentRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(HrLeavePaymentRepo, data);
        }
        if (data.HrLeavePaymentDtl != null) {
            data.HrLeavePaymentDtl = modelService.saveDtls(HrLeavePaymentDtlRepo, data, data.HrLeavePaymentDtl);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            HrLeavePaymentRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
    @Transactional
    public boolean delete(HrLeavePayment data) {
       boolean x = dao.deleteByData(data); 
        return x;
    }
    
//    @Transactional
//    public boolean delete2(HrLeavePaymentDtl data) {
//       boolean x = dao.deleteByDtlData(data);
//        return x;
//    }
    
}
