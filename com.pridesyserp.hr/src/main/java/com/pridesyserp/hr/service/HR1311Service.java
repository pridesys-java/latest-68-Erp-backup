package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAppInfoComNote;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import com.pridesyserp.hr.jpa.repo.HrAppInfoComFileRepo;
import com.pridesyserp.hr.jpa.repo.SaAppsetApprovalRepo;
import java.util.ArrayList;
import org.springframework.transaction.annotation.Transactional;
//#IMPORT_SECTION#

@Service
public class HR1311Service {

    @Autowired
    ModelService modelService;

    @Autowired
    AuthService auth;

    @Autowired
    SaAppsetApprovalRepo saAppsetApprovalRepo;

    @Autowired
    HrAppInfoComFileRepo hrAppInfoComFileRepo;

    @Transactional
    public List<SaAppsetApproval> saveApprovalPath(List<SaAppsetApproval> data) {

        List<SaAppsetApproval> resultApprovalList = new ArrayList<>();

        List approvalNoList = saAppsetApprovalRepo.findAllByRefPkNo(data.get(0).REF_PK_NO);

        if (!approvalNoList.isEmpty()) {
            approvalNoList.forEach(approvalNo -> {
                saAppsetApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            });
        }

        for (SaAppsetApproval approval : data) {
            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(saAppsetApprovalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }

    @Transactional
    public HrAppInfoComNote saveFileNote(HrAppInfoComNote data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrAppInfoComFileRepo, data);
        } else if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrAppInfoComFileRepo, data);
        } else if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrAppInfoComFileRepo.deleteById(data.pickNo());
        }

        return data;
    }

}
