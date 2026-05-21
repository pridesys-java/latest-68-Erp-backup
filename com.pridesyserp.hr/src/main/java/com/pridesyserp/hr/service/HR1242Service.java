package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrPrlApproval;
import com.pridesyserp.hr.jpa.repo.HrPrlApprovalRepo;
import com.pridesyserp.hr.jpa.entity.HrOfficeOrderText;
import com.pridesyserp.hr.jpa.repo.HrOfficeOrderTextRepo;
import com.pridesyserp.hr.jpa.repo.HrOfficeorderReceiverRepo;
import com.pridesyserp.hr.jpa.entity.HrOfficeorderReceiverTemp;
import com.pridesyserp.hr.jpa.repo.HrOfficeorderReceiverTempRepo;
//#IMPORT_SECTION#




@Service
public class HR1242Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrPrlApprovalRepo hrPrlApprovalRepo;

    @Transactional
    public List<HrPrlApproval> hrPrlApproveList(List<HrPrlApproval> data) {
        return modelService.saveDtls(hrPrlApprovalRepo, data);
    }

        @Autowired
    HrOfficeOrderTextRepo hrOfficeOrderTextRepo;

    @Autowired
    HrOfficeorderReceiverRepo hrOfficeorderReceiverRepo;

    @Transactional
    public HrOfficeOrderText hrOfficeorderReceiverSingle(HrOfficeOrderText data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrOfficeOrderTextRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrOfficeOrderTextRepo, data);
        }
        if(data.HR_OFFICEORDER_RECEIVER != null){
            data.HR_OFFICEORDER_RECEIVER = modelService.saveDtls(hrOfficeorderReceiverRepo, data, data.HR_OFFICEORDER_RECEIVER);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrOfficeOrderTextRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    HrOfficeorderReceiverTempRepo hrOfficeorderReceiverTempRepo;

    @Transactional
    public List<HrOfficeorderReceiverTemp> hrOfficeorderReceiverTempList(List<HrOfficeorderReceiverTemp> data) {
        return modelService.saveDtls(hrOfficeorderReceiverTempRepo, data);
    }

    //#API_SECTION#



} 
