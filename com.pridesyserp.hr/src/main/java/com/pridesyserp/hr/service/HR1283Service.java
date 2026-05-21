package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrPromtransreqApproval;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.repo.HrAdvReqApprovalRepo;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqApprovalRepo;
import java.util.ArrayList;
//#IMPORT_SECTION#

@Service
public class HR1283Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPromtransreqApprovalRepo approvalRepo;

    @Autowired
    HrPromtransreqApprovalRepo hrPromtransreqApprovalRepo;

    @Transactional
    public List<HrPromtransreqApproval> saveApprovalList(List<HrPromtransreqApproval> approvalList) {

        List<HrPromtransreqApproval> resultApprovalList = new ArrayList();

        HrPromtransreqApproval advReqApproval = approvalList.get(0);

        List approvalNoList = approvalRepo.findAllApprovalNoByPromTransReqNo(advReqApproval.PROMTRANSREQ_NO);

        if (!approvalNoList.isEmpty()) {
            for (Object approvalNo : approvalNoList) {
                approvalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            }
        }

        for (HrPromtransreqApproval approval : approvalList) {
            approval.SQL_STATE = 1L;
            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(approvalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }

    //#API_SECTION#
}
