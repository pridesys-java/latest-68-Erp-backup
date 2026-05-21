package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrPrlApproval;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.entity.HrPrlCom;
import com.pridesyserp.hr.jpa.repo.HrPrlApprovalRepo;
import com.pridesyserp.hr.jpa.repo.HrPrlComRepo;
import com.pridesyserp.hr.jpa.repo.HrPrlComMemberRepo;
import java.util.ArrayList;
import java.util.List;
//#IMPORT_SECTION#

@Service
public class HR1245Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPrlComRepo hrPrlComRepo;

    @Autowired
    HrPrlComMemberRepo hrPrlComMemberRepo;

    @Autowired
    HrPrlApprovalRepo hrPrlApprovalRepo;

    @Transactional
    public HrPrlCom savePrlComm(HrPrlCom data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPrlComRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPrlComRepo, data);
        }
        if (data.DTL_LIST != null) {
            deleteExistingMemberData(data);
            data.DTL_LIST = modelService.saveDtls(hrPrlComMemberRepo, data, data.DTL_LIST);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPrlComRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public List<HrPrlApproval> saveApprovalPath(List<HrPrlApproval> data) {
        List<HrPrlApproval> resultApprovalList = new ArrayList();

        List approvalNoList = hrPrlApprovalRepo.findAllByPrlComNo(data.get(0).PRL_COM_NO);

        if (!approvalNoList.isEmpty()) {
            approvalNoList.forEach(approvalNo -> {
                hrPrlApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            });
        }

        for (HrPrlApproval approval : data) {

            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(hrPrlApprovalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }
    
    @Transactional
    private void deleteExistingMemberData(HrPrlCom data) {
        
        List dataList = hrPrlComMemberRepo.findAllByPrlComNo(data.PRL_COM_NO);

        if (!dataList.isEmpty()) {
            dataList.forEach(t -> {
                hrPrlComMemberRepo.deleteAllByComNo(Long.parseLong(t.toString()));
            });
        }
    }

    //#API_SECTION#

    
}
