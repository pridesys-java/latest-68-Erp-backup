/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1286Dao;
import com.pridesyserp.hr.dto.HR1286Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionTran;
import com.pridesyserp.hr.jpa.repo.HrBillPaymentRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HR1286Service {
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    HrBillPaymentRepo masterRepo;
    
    @Autowired
    HR1286Dao dao;
    
    @Transactional
    public List<HrPensionTran> save(List<HrPensionTran> data) {
        return modelService.saveDtls(masterRepo, data);
    }
    
    @Transactional
    public List<HR1286Dto> createBillPayment(List<HR1286Dto> data) {

           try{
                data.forEach(
                        e ->{
                Map result = dao.createBillPayment(e);
                e.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                e.P_OUT_CODE = result.get("P_OUT_MSG").toString();
                        } );
           } catch(Exception e) {
               
           }

        return data;

    }
    
//    @Transactional
//    public boolean delete(Long id) {
//           masterRepo.deleteById(id);
//           return true;
//    }
    
}
