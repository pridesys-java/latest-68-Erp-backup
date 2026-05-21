package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrPromtransFile;
import com.pridesyserp.hr.jpa.repo.HrPromtransFileRepo;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqRepo;
import com.pridesyserp.hr.jpa.entity.HrPromtransreqApproval;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqApprovalRepo;
//#IMPORT_SECTION#



@Service
public class HR1307Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrPromtransFileRepo hrPromtransFileRepo;

    @Autowired
    HrPromtransreqRepo hrPromtransreqRepo;

    @Transactional
    public HrPromtransFile hrPromtransFileSingle(HrPromtransFile data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPromtransFileRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPromtransFileRepo, data);
        }
        if(data.HR_PROMTRANSREQ != null){
            data.HR_PROMTRANSREQ = modelService.saveDtls(hrPromtransreqRepo, data, data.HR_PROMTRANSREQ);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPromtransFileRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    HrPromtransreqApprovalRepo hrPromtransreqApprovalRepo;

    @Transactional
    public List<HrPromtransreqApproval> hrPromtransApprovalList(List<HrPromtransreqApproval> data) {
        return modelService.saveDtls(hrPromtransreqApprovalRepo, data);
    }

    //#API_SECTION#


} 
