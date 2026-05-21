package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrDiscipClaimOrder;
import com.pridesyserp.hr.jpa.repo.HrDiscipClaimOrderRepo;
//#IMPORT_SECTION#

@Service
public class HR1271Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrDiscipClaimOrderRepo hrDiscipClaimOrderRepo;

    @Transactional
    public HrDiscipClaimOrder hrDiscipClaimOrder(HrDiscipClaimOrder data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrDiscipClaimOrderRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrDiscipClaimOrderRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrDiscipClaimOrderRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
