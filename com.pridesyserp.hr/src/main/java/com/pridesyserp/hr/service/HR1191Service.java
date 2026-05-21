package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1191Dao;
import com.pridesyserp.hr.jpa.entity.HrLoanadvoffApproval;
import com.pridesyserp.hr.jpa.entity.HrLoanadvoffOrder;
import com.pridesyserp.hr.jpa.entity.HrLoanadvoffOrderDtl;
import com.pridesyserp.hr.jpa.repo.HrLoanadvoffApprovalRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanadvoffOrderDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanadvoffOrderRepo;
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
public class HR1191Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrLoanadvoffOrderRepo masterRepo;

    @Autowired
    HrLoanadvoffOrderDtlRepo dtlRepo;

    @Autowired
    HrLoanadvoffApprovalRepo approvalRepo;

    @Autowired
    HR1191Dao dao;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrLoanadvoffOrder saveOfficeOrder(HrLoanadvoffOrder master) {

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.LOANADVOFF_ORDER_ID = keyDao.getId("HR_LOANADVOFF_ORDER", "LOANADVOFF_ORDER_ID", null, null, master.LOANADVOFF_ORDER_NO<100?"2022-0":"2022-", null);
        }
        master = modelService.save(masterRepo, master);

        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    public List<HrLoanadvoffApproval> saveApprovalPath(List<HrLoanadvoffApproval> approvalList) {

        List<HrLoanadvoffApproval> resultApprovalList = new ArrayList();

        HrLoanadvoffApproval advReqApproval = approvalList.get(0);

        List approvalNoList = approvalRepo.findAllApprovalNoByLoanAdvOffOrderNo(advReqApproval.LOANADVOFF_ORDER_NO);

        if (!approvalNoList.isEmpty()) {
            for (Object approvalNo : approvalNoList) {
                approvalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            }
        }

        for (HrLoanadvoffApproval approval : approvalList) {
            approval.SQL_STATE = 1L;
            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(approvalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }

    @Transactional
    public HrLoanadvoffOrder removeOfficeOrder(HrLoanadvoffOrder master) {

        // delete dtl data
        if (master.DTL_LIST != null) {
            for (HrLoanadvoffOrderDtl dtl : master.DTL_LIST) {
                dtlRepo.deleteById(dtl.LOANADVOFF_ORDERDTL_NO);
            }
        }
        // delete approval data
        List<Long> approvalList = approvalRepo.findAllApprovalNoByLoanAdvOffOrderNo(master.LOANADVOFF_ORDER_NO);
        
        if (!approvalList.isEmpty()) {
            for (Long approvalNo : approvalList) {
                approvalRepo.deleteById(approvalNo);
            }
        }
        // delete master data
        masterRepo.deleteById(master.LOANADVOFF_ORDER_NO);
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

}
