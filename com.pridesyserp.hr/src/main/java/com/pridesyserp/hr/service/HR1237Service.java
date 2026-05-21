package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrPromtransreqApproval;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqApprovalRepo;
//#IMPORT_SECTION#


@Service
public class HR1237Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrPromtransreqApprovalRepo hrPromtransreqApprovalRepo;

    @Transactional
    public List<HrPromtransreqApproval> hrPromtransreqApprovalList(List<HrPromtransreqApproval> data) {
        return modelService.saveDtls(hrPromtransreqApprovalRepo, data);
    }

    //#API_SECTION#

} 
