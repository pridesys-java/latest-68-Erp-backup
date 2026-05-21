package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1205Dao;
import com.pridesyserp.hr.jpa.entity.HrLoanadvreqApproval;
import com.pridesyserp.hr.jpa.repo.HrLoanadvreqApprovalRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author rajuan
 */
@Service
public class HR1205Service {

    @Autowired
    HR1205Dao dao;

    @Autowired
    ModelService modelService;

    @Autowired
    HrLoanadvreqApprovalRepo hrLoanadvreqApprovalRepo;

    public Map procLoanStatusUpdate(Map<String, Object> params) {
        return dao.procLoanStatusUpdate(params);
    }

    @Transactional
    public List<HrLoanadvreqApproval> saveApprovalList(List<HrLoanadvreqApproval> dataList) {
        
        List<HrLoanadvreqApproval> resultApprovalList = new ArrayList();

        List approvalNoList = hrLoanadvreqApprovalRepo.findAllByAvdReqNo(dataList.get(0).LOANADVREQ_NO);

        if (!approvalNoList.isEmpty()) {
            approvalNoList.forEach(approvalNo -> {
                hrLoanadvreqApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            });
        }

        for (HrLoanadvreqApproval approval : dataList) {

            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(hrLoanadvreqApprovalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }

    @Transactional
    public List<HrLoanadvreqApproval> hrLoanadvreqApprovalList(List<HrLoanadvreqApproval> data) {
        return modelService.saveDtls(hrLoanadvreqApprovalRepo, data);
    }

    //#API_SECTION#

}
