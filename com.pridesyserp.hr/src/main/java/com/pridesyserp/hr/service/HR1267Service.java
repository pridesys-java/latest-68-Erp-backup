package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrSelGrdApproval;
import com.pridesyserp.hr.jpa.repo.HrSelGrdApprovalRepo;
//#IMPORT_SECTION#

@Service
public class HR1267Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrSelGrdApprovalRepo hrSelGrdApprovalRepo;

    @Transactional
    public List<HrSelGrdApproval> hrSelGrdApprovalList(List<HrSelGrdApproval> data) {
        return modelService.saveDtls(hrSelGrdApprovalRepo, data);
    }

    //#API_SECTION#
}
