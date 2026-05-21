package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import com.pridesyserp.hr.dao.HR1213Dao;
import org.springframework.stereotype.Service; 
import com.pridesyserp.hr.jpa.entity.HrPensionEmp;
import com.pridesyserp.hr.jpa.entity.HrPensionRelative;
import com.pridesyserp.hr.jpa.repo.HrPensionEmpRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionPaymentOrderRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionRelativeRepo;
import java.util.List;
//#IMPORT_SECTION#



@Service
public class HR1213Service {

    @Autowired
    ModelService modelService;
    
    @Autowired
    AuthService auth;
    
    @Autowired
    HR1213Dao dao;

    @Autowired
    HrPensionEmpRepo hrPensionEmpRepo;

    @Autowired
    HrPensionPaymentOrderRepo hrPensionPaymentOrderRepo;
    
    @Autowired
    HrPensionRelativeRepo hrPensionRelativeRepo;

//    @Transactional
    public HrPensionEmp savehrPensionEmp(HrPensionEmp data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPensionEmpRepo, data);
        }
        
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPensionEmpRepo, data);
        }    
            
        if (data.HrPensionPaymentOrder != null && data.HrPensionPaymentOrder.size()>0) {
            data.HrPensionPaymentOrder.forEach(
                    e ->{
        
        if (e.SQL_STATE == Model.SQL_STATE_UPDATE) {
            e = modelService.save(hrPensionPaymentOrderRepo, e);
        }
        if (e.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(e);
            e = modelService.save(hrPensionPaymentOrderRepo, e);
        }
        
        if (e.SQL_STATE == Model.SQL_STATE_DELETE) {
             if (e.HrPensionRelative != null)
                 System.out.println("Delete Relative record first");
             else       
                 hrPensionPaymentOrderRepo.deleteById(e.pickNo());
        }   
        
                       }
        );
//          data.HrPensionPaymentOrder = modelService.saveDtls(hrPensionPaymentOrderRepo, data, data.HrPensionPaymentOrder);
        }
        
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPensionEmpRepo.deleteById(data.pickNo());
        }
        
         return data;
    }
            
            



    @Transactional
    public List<HrPensionRelative> hrPensionRelative(List<HrPensionRelative> data) {
        return modelService.saveDtls(hrPensionRelativeRepo, data);
    }

    //#API_SECTION#


} 
