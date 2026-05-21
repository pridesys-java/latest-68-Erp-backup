package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1194Dao;
import com.pridesyserp.hr.jpa.entity.HrLoanadvoffApproval;
import com.pridesyserp.hr.jpa.repo.HrLoanadvoffApprovalRepo;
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
public class HR1194Service {

    @Autowired
    HR1194Dao dao;

    @Autowired
    ModelService modelService;

    @Autowired
    HrLoanadvoffApprovalRepo repo;

    @Autowired
    HrLoanadvoffApprovalRepo hrLoanadvoffApprovalRepo;

    @Transactional
    public Map procLoanStatusUpdate(Map<String, Object> data) {

        return dao.procLoanStatusUpdate(data);
    }

    public List<HrLoanadvoffApproval> saveApprovalList(List<HrLoanadvoffApproval> dataList) {
        return modelService.saveDtls(repo, dataList);
    }

    @Transactional
    public List<HrLoanadvoffApproval> hrLoanadvoffApprovalList(List<HrLoanadvoffApproval> data) {
        return modelService.saveDtls(hrLoanadvoffApprovalRepo, data);
    }

    //#API_SECTION#
}
