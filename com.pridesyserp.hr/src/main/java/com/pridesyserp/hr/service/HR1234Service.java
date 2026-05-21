package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrPrlApproval;
import com.pridesyserp.hr.jpa.repo.HrPrlApprovalRepo;
//#IMPORT_SECTION#


@Service
public class HR1234Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrPrlApprovalRepo hrPrlApprovalRepo;

    @Transactional
    public List<HrPrlApproval> hrPrlApprovalList(List<HrPrlApproval> data) {
        return modelService.saveDtls(hrPrlApprovalRepo, data);
    }

    //#API_SECTION#

} 
