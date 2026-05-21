package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrPromtransreqCom;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqComRepo;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqComMemberRepo;
//#IMPORT_SECTION#


@Service
public class HR1226Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPromtransreqComRepo hrPromtransreqComRepo;

    @Autowired
    HrPromtransreqComMemberRepo hrPromtransreqComMemberRepo;

    @Transactional
    public HrPromtransreqCom hrPromtransreqCom(HrPromtransreqCom data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPromtransreqComRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPromtransreqComRepo, data);
        }
        if(data.HR_PROMTRANSREQ_COM_MEMBER != null){  // if error, add @Transient public List<ChildModel> DTL_LIST; in master model
            data.HR_PROMTRANSREQ_COM_MEMBER = modelService.saveDtls(hrPromtransreqComMemberRepo, data, data.HR_PROMTRANSREQ_COM_MEMBER);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPromtransreqComRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
