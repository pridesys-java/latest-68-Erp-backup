/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1151Dao;
import com.pridesyserp.hr.jpa.entity.HrElPayment;
import com.pridesyserp.hr.jpa.repo.HrElPaymentRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1151Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrElPaymentRepo masterRepo;

    @Autowired
    ModelService modelService;
    @Autowired
    HR1151Dao dao;

    @Transactional
    public List<HrElPayment> save(List<HrElPayment> masterList) {

        for (HrElPayment master : masterList) {
            
            if(master.EL_AMOUNT==null)
            {
            master.EL_AMOUNT=0.00;
            }
            if (master.PERDAY_SALARY == null) {
                master.PERDAY_SALARY = 0.00;
            }

            if (master.DED_AMOUNT == null) {
                master.DED_AMOUNT = 0.00;
            }
            if (master.TOTAL_PAY == null) {
                master.TOTAL_PAY = 0.00;
            }
            
            if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
                masterRepo.update(master.EL_PAYMENT_NO, master.EL_AMOUNT, master.PERDAY_SALARY, master.DED_AMOUNT, master.TOTAL_PAY);
            } else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {          
                 masterRepo.deleteByPk(master.EL_PAYMENT_NO);                
            }
            else if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
                modelService.bindAccessInfoWithNoWhenInsert(master);
                master = modelService.save(masterRepo, master);
            }
            
        
        }
        return masterList;
    }

    @Transactional
    public Map getCopyOne(HrElPayment data) {
        Map result = dao.processGetCopy(data);
        return result;
    }
}
