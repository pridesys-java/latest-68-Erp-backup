package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.PfAdvancePayment;
import com.pridesyserp.hr.jpa.repo.PfAdvancePaymentRepo;
//#IMPORT_SECTION#

@Service
public class HR1023Service {

    @Autowired
    ModelService modelService;

    @Autowired
    PfAdvancePaymentRepo pfAdvancePaymentRepo;

    @Transactional
    public PfAdvancePayment pfAdvancePayment(PfAdvancePayment data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(pfAdvancePaymentRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(pfAdvancePaymentRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            pfAdvancePaymentRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
