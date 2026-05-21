package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrLoanDocsetup;
import com.pridesyserp.hr.jpa.repo.HrLoanDocsetupRepo;
//#IMPORT_SECTION#


@Service
public class HR1200Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrLoanDocsetupRepo hrLoanDocsetupRepo;

    @Transactional
    public List<HrLoanDocsetup> hrLoanDocsetup(List<HrLoanDocsetup> data) {
        return modelService.saveDtls(hrLoanDocsetupRepo, data);
    }

    //#API_SECTION#

} 
