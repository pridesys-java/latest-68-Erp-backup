package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1192Dao;
import com.pridesyserp.hr.jpa.entity.HrLoanadvpayApproval;
import com.pridesyserp.hr.jpa.repo.HrLoanadvpayApprovalRepo;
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
public class HR1192Service {

    @Autowired
    HR1192Dao dao;

    @Autowired
    ModelService modelService;

    @Autowired
    HrLoanadvpayApprovalRepo repo;

    @Autowired
    HrLoanadvpayApprovalRepo hrLoanadvpayApprovalRepo;

    public List<HrLoanadvpayApproval> saveApprovalList(List<HrLoanadvpayApproval> dataList) {
        return modelService.saveDtls(repo, dataList);
    }

    public Map procLoanStatusUpdate(Map<String, Object> data) {
        return dao.procLoanStatusUpdate(data);
    }

    @Transactional
    public List<HrLoanadvpayApproval> hrLoanadvpaymentApprovalList(List<HrLoanadvpayApproval> data) {
        return modelService.saveDtls(hrLoanadvpayApprovalRepo, data);
    }

    //#API_SECTION#
}
