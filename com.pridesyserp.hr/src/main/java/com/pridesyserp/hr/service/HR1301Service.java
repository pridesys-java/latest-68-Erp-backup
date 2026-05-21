package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrSelGrdOrderApproval;
import com.pridesyserp.hr.jpa.repo.HrSelGrdOrderApprovalRepo;
//#IMPORT_SECTION#


@Service
public class HR1301Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrSelGrdOrderApprovalRepo hrSelGrdOrderApprovalRepo;

    @Transactional
    public List<HrSelGrdOrderApproval> hrSelGrdOrderApprovalList(List<HrSelGrdOrderApproval> data) {
        return modelService.saveDtls(hrSelGrdOrderApprovalRepo, data);
    }

    //#API_SECTION#

} 
