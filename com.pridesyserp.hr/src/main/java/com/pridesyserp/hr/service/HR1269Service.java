package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrDiscipClaimApproval;
import com.pridesyserp.hr.jpa.repo.HrDiscipClaimApprovalRepo;
import com.pridesyserp.hr.jpa.entity.HrDiscipClaim;
import com.pridesyserp.hr.jpa.repo.HrDiscipClaimRepo;
//#IMPORT_SECTION#

@Service
public class HR1269Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrDiscipClaimApprovalRepo hrDiscipClaimApprovalRepo;

    @Autowired
    HrDiscipClaimRepo hrDiscipClaimRepo;

    @Transactional
    public List<HrDiscipClaimApproval> hrDiscipClaimApproval(List<HrDiscipClaimApproval> data) {
        return modelService.saveDtls(hrDiscipClaimApprovalRepo, data);
    }

    @Transactional
    public HrDiscipClaim hrDiscipClaim(HrDiscipClaim data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrDiscipClaimRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrDiscipClaimRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrDiscipClaimRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
