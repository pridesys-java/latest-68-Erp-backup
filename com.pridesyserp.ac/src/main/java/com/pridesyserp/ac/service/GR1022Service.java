package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.GR1022Dao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.ac.jpa.entity.SlNegotiation;
import com.pridesyserp.ac.jpa.repo.AcNegotiationRepo;
import com.pridesyserp.ac.jpa.repo.AcRealizationRepo;
import com.pridesyserp.ac.jpa.repo.AcPaymentDiscountRepo;
import com.pridesyserp.ac.jpa.repo.AcPayAdvicedtlRepo;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.ac.jpa.entity.SlRealizedDiscountHead;
import com.pridesyserp.ac.jpa.repo.AcRealizedDiscountHeadRepo;
//#IMPORT_SECTION#

@Service
public class GR1022Service {

    @Autowired
    ModelService modelService;

    @Autowired
    AcNegotiationRepo acNegotiationRepo;

    @Autowired
    AcRealizationRepo acRealizationRepo;

    @Autowired
    AcPaymentDiscountRepo acPaymentDiscountRepo;

    @Autowired
    AcPayAdvicedtlRepo acPayAdvicedtlRepo;

    @Autowired
    private KeyDao keyDao;

    @Autowired
    private GR1022Dao gR1022Dao;

    @Transactional
    public SlNegotiation grExportRealizationGmtSingle(SlNegotiation data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            if (data.GL_POST_REALDATE != null) {
                modelService.bindAccessInfoWithNoWhenInsert(data);
            }
            data = modelService.save(acNegotiationRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data.NEGOTIATION_ID = gR1022Dao.getSlNogotiationId("GR_1022", "SL_NEGOTIATION", "NEGOTIATION_ID");
            data = modelService.save(acNegotiationRepo, data);
        }
        if (data.SL_REALIZATION_LIST != null) {
            data.SL_REALIZATION_LIST = modelService.saveDtls(acRealizationRepo, data, data.SL_REALIZATION_LIST);
        }
        if (data.SL_PAYMENT_DISCOUNT_LIST != null) {
            data.SL_PAYMENT_DISCOUNT_LIST = modelService.saveDtls(acPaymentDiscountRepo, data, data.SL_PAYMENT_DISCOUNT_LIST);
        }
        if (data.SL_PAY_ADVICEDTL_LIST != null) {
            data.SL_PAY_ADVICEDTL_LIST = modelService.saveDtls(acPayAdvicedtlRepo, data, data.SL_PAY_ADVICEDTL_LIST);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            acNegotiationRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    AcRealizedDiscountHeadRepo acRealizedDiscountHeadRepo;

    @Transactional
    public List<SlRealizedDiscountHead> slRealizedDiscountHeadList(List<SlRealizedDiscountHead> data) {
        return modelService.saveDtls(acRealizedDiscountHeadRepo, data);
    }

    //#API_SECTION#
}
