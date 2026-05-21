package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrNocApproval;
import com.pridesyserp.hr.jpa.repo.HrNocApprovalRepo;
import java.util.ArrayList;
import com.pridesyserp.hr.jpa.entity.HrNocApproval;
import com.pridesyserp.hr.jpa.repo.HrNocApprovalRepo;
import com.pridesyserp.hr.jpa.entity.HrNocApproval;
import com.pridesyserp.hr.jpa.repo.HrNocApprovalRepo;
//#IMPORT_SECTION#



@Service
public class HR1262Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrNocApprovalRepo hrNocApprovalRepo;

    @Transactional
    public List<HrNocApproval> saveNocApproval(List<HrNocApproval> dataList) {
        
        List<HrNocApproval> resultApprovalList = new ArrayList();

        List approvalNoList = hrNocApprovalRepo.findAllByNocNo(dataList.get(0).NOC_NO);

        if (!approvalNoList.isEmpty()) {
            approvalNoList.forEach(approvalNo -> {
                hrNocApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            });
        }

        for (HrNocApproval approval : dataList) {
            
            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(hrNocApprovalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }

        @Transactional
    public List<HrNocApproval> hrNocApprovalList(List<HrNocApproval> data) {
        return modelService.saveDtls(hrNocApprovalRepo, data);
    }

    //#API_SECTION#


}
