package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService; 
import com.pridesyserp.hr.dao.HR1219Dao;
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import com.pridesyserp.hr.jpa.entity.HrPensionBank;
import com.pridesyserp.hr.jpa.entity.HrPensionBankBranch;
import com.pridesyserp.hr.jpa.repo.HrPensionBankRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionBankBranchRepo;
import org.springframework.http.HttpStatus;
//#IMPORT_SECTION#


@Service
public class HR1219Service {

    @Autowired
    ModelService modelService;
    
    @Autowired
    AuthService auth;
    
    @Autowired
    HR1219Dao dao;

    @Autowired
    HrPensionBankRepo hrPensionBankRepo;

    @Autowired
    HrPensionBankBranchRepo hrPensionBankBranchRepo;

    @Transactional
    public HrPensionBank hrPensionBankSave(HrPensionBank data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPensionBankRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPensionBankRepo, data);
        }
        if (!data.HrPensionBankBranch.isEmpty() && data.HrPensionBankBranch.size()>0){  
            data.HrPensionBankBranch = modelService.saveDtls(hrPensionBankBranchRepo, data, data.HrPensionBankBranch);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPensionBankRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
    @Transactional
    public boolean delete(HrPensionBank data) {
      boolean x = dao.deleteByData(data);
        return x;
    }
    
    @Transactional
    public boolean delete2(HrPensionBankBranch data) { 
        boolean x = dao.deleteByDtlData(data);
        return x;
        
    }
    
//    @Transactional
//    public boolean delete(Long pensionBankNo) {
//    hrPensionBankBranchRepo.delete(pensionBankNo);
//    hrPensionBankRepo.deleteById(pensionBankNo);
//       return true;
//    }

    //#API_SECTION#

} 
