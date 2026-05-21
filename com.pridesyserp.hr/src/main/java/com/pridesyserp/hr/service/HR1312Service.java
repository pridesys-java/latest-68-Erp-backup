package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import com.pridesyserp.hr.jpa.repo.SaAppsetApprovalRepo;
import java.util.ArrayList;
import org.springframework.transaction.annotation.Transactional;
//#IMPORT_SECTION#

@Service
public class HR1312Service {

    @Autowired
    ModelService modelService;

    @Autowired
    SaAppsetApprovalRepo saAppsetApprovalRepo;

    @Transactional
    public List<SaAppsetApproval> saveApprovalPath(List<SaAppsetApproval> data) {

        List<SaAppsetApproval> resultApprovalList = new ArrayList<>();

        List approvalNoList = saAppsetApprovalRepo.findAllByRefPkNo(data.get(0).REF_PK_NO);

        if (!approvalNoList.isEmpty()) {
            approvalNoList.forEach(approvalNo -> {
                saAppsetApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            });
        }

        for (SaAppsetApproval approval : data) {
            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(saAppsetApprovalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }

}
