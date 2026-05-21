package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1193Dao;
import com.pridesyserp.hr.jpa.entity.HrLoanAdvPayOrder;
import com.pridesyserp.hr.jpa.entity.HrLoanAdvPayOrderDtl;
import com.pridesyserp.hr.jpa.entity.HrLoanadvoffOrderDtl;
import com.pridesyserp.hr.jpa.entity.HrLoanadvpayApproval;
import com.pridesyserp.hr.jpa.repo.HrLoanAdvPayOrderDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanAdvPayOrderRepo;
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
public class HR1193Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrLoanAdvPayOrderRepo masterRepo;

    @Autowired
    HrLoanAdvPayOrderDtlRepo dtlRepo;

    @Autowired
    HrLoanadvpayApprovalRepo approvalRepo;

    @Autowired
    HR1193Dao dao;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrLoanAdvPayOrder saveLoanAdvancePayOrder(HrLoanAdvPayOrder master) {

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

            modelService.bindAccessInfoWithNoWhenInsert(master);

            // pending
//            master.LOANADVPAY_ORDER_ID = keyDao.getId("HR_LOANADVPAY_ORDER", "LOANADVPAY_ORDER_ID",
//                    master.LOANADVPAY_ORDER_NO, master.LOANADVPAY_DATE, "LOA/PAY/", null);
        }
        master = modelService.save(masterRepo, master);

        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    @Transactional
    public Map procApprove(Map<String, Object> data) {

        Map result = dao.procApprove(data);

        return result;
    }

    @Transactional
    public Map procSendToApproval(Map<String, Object> data) {

        Map result = dao.procSendToApproval(data);

        return result;
    }

    @Transactional
    public List<HrLoanadvpayApproval> saveApprovalPath(List<HrLoanadvpayApproval> dataList) {
        return modelService.saveDtls(approvalRepo, dataList);
    }

    @Transactional
    public HrLoanAdvPayOrder removePayOrder(HrLoanAdvPayOrder master) {
        
        // delete dtl data
        if (master.DTL_LIST != null) {
            for (HrLoanAdvPayOrderDtl dtl : master.DTL_LIST) {
                dtlRepo.deleteById(dtl.LOANADVPAY_ORDERDTL_NO);
            }
        }
        // delete approval data
        List<Long> approvalList = approvalRepo.findAllApprovalNoByPayOrderNo(master.LOANADVPAY_ORDER_NO);

        if (!approvalList.isEmpty()) {
            for (Long approvalNo : approvalList) {
                approvalRepo.deleteById(approvalNo);
            }
        }
        // delete master data
        masterRepo.deleteById(master.LOANADVPAY_ORDER_NO);
        return master;
    }

    @Autowired
    HrLoanadvpayApprovalRepo hrLoanadvpayApprovalRepo;

    @Transactional
    public List<HrLoanadvpayApproval> hrLoanadvpayApprovalList(List<HrLoanadvpayApproval> data) {
        return modelService.saveDtls(hrLoanadvpayApprovalRepo, data);
    }

    //#API_SECTION#

}
