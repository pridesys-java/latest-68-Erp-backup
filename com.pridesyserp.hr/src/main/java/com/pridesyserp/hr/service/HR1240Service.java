package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrPrlApproval;
import com.pridesyserp.hr.jpa.repo.HrPrlApprovalRepo;
import java.util.ArrayList;
//#IMPORT_SECTION#

@Service
public class HR1240Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPrlApprovalRepo hrPrlApprovalRepo;

    @Transactional
    public List<HrPrlApproval> saveApprovalPath(List<HrPrlApproval> data) {
        List<HrPrlApproval> resultApprovalList = new ArrayList();

        List approvalNoList = hrPrlApprovalRepo.findAllByAppNoAndAppProcessTypeNo(data.get(0).PRL_APP_NO, 
                                                                                  data.get(0).APP_PROCESSTYPE_NO);

        if (!approvalNoList.isEmpty()) {
            approvalNoList.forEach(approvalNo -> {
                hrPrlApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            });
        }

        for (HrPrlApproval approval : data) {

            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(hrPrlApprovalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }

    //#API_SECTION#
}
