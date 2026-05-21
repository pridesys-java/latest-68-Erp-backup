package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrPromtransreqApproval;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqApprovalRepo;
import com.pridesyserp.hr.jpa.entity.HrPromtransreqComMember;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqComMemberRepo;
//#IMPORT_SECTION#



@Service
public class HR1223Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrPromtransreqApprovalRepo hrPromtransreqApprovalRepo;

    @Transactional
    public List<HrPromtransreqApproval> hrPromtranseqApproval(List<HrPromtransreqApproval> data) {
        return modelService.saveDtls(hrPromtransreqApprovalRepo, data);
    }

    @Autowired
    HrPromtransreqComMemberRepo hrPromtransreqComMemberRepo;

    @Transactional
    public List<HrPromtransreqComMember> hrPromtransreqComMemberList(List<HrPromtransreqComMember> data) {
        return modelService.saveDtls(hrPromtransreqComMemberRepo, data);
    }

    //#API_SECTION#


} 
