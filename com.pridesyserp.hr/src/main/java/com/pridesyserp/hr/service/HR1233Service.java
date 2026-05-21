package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrPromtransreqOrder;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqOrderRepo;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqOrderdtlRepo;
import com.pridesyserp.hr.jpa.entity.HrPromtransreqOrderApproval;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqOrderApprovalRepo;
//#IMPORT_SECTION#



@Service
public class HR1233Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrPromtransreqOrderRepo hrPromtransreqOrderRepo;

    @Autowired
    HrPromtransreqOrderdtlRepo hrPromtransreqOrderdtlRepo;

    @Transactional
    public HrPromtransreqOrder hrPromtransreqOrderSingle(HrPromtransreqOrder data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPromtransreqOrderRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPromtransreqOrderRepo, data);
        }
        if(data.HR_PROMTRANSREQ_ORDERDTL != null){
            data.HR_PROMTRANSREQ_ORDERDTL = modelService.saveDtls(hrPromtransreqOrderdtlRepo, data, data.HR_PROMTRANSREQ_ORDERDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPromtransreqOrderRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    HrPromtransreqOrderApprovalRepo hrPromtransreqOrderApprovalRepo;

    @Transactional
    public List<HrPromtransreqOrderApproval> hrPromtranOrderApprvalList(List<HrPromtransreqOrderApproval> data) {
        return modelService.saveDtls(hrPromtransreqOrderApprovalRepo, data);
    }

    //#API_SECTION#


} 
