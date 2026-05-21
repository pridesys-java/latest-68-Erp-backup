package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrNocOrderApproval;
import com.pridesyserp.hr.jpa.repo.HrNocOrderApprovalRepo;
//#IMPORT_SECTION#


@Service
public class HR1297Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrNocOrderApprovalRepo hrNocOrderApprovalRepo;

    @Transactional
    public List<HrNocOrderApproval> hrNocOrderApprovalList(List<HrNocOrderApproval> data) {
        return modelService.saveDtls(hrNocOrderApprovalRepo, data);
    }

    //#API_SECTION#

} 
