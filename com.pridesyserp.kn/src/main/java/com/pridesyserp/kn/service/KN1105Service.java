package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.kn.jpa.entity.GrPidtl;
import com.pridesyserp.kn.jpa.repo.KnPidtlRepo;
import com.pridesyserp.kn.jpa.entity.GrPi;
import com.pridesyserp.kn.jpa.repo.KnPiRepo;
import com.pridesyserp.kn.jpa.entity.GrPi;
import com.pridesyserp.kn.jpa.repo.KnPiRepo;
import com.pridesyserp.kn.jpa.repo.KnPibookingRepo;
import com.pridesyserp.kn.jpa.entity.GrPi;
import com.pridesyserp.kn.jpa.repo.KnPiRepo;
import com.pridesyserp.kn.jpa.repo.KnPisuggestedlcRepo;
import com.pridesyserp.kn.jpa.repo.KnPisuggbudgetRepo;
import com.pridesyserp.kn.jpa.repo.KnPipaymentchargeRepo;
import com.pridesyserp.kn.jpa.repo.KnPiHsCodeRepo;
import com.pridesyserp.kn.jpa.entity.GrPi;
import com.pridesyserp.kn.jpa.repo.KnPiRepo;
import com.pridesyserp.kn.jpa.entity.GrPi;
import com.pridesyserp.kn.jpa.repo.KnGrBilldependencyRepo;
import com.pridesyserp.kn.jpa.repo.KnPiRepo;
//#IMPORT_SECTION#

@Service
public class KN1105Service {

    @Autowired
    ModelService modelService;

    @Autowired
    KnPidtlRepo knPidtlRepo;

    @Transactional
    public List<GrPidtl> grPidtlList(List<GrPidtl> data) {
        return modelService.saveDtls(knPidtlRepo, data);
    }

    @Autowired
    KnPiRepo knPiRepo;

    @Autowired
    KnPibookingRepo knPibookingRepo;

    @Autowired
    KnPisuggestedlcRepo knPisuggestedlcRepo;

    @Autowired
    KnPisuggbudgetRepo knPisuggbudgetRepo;

    @Autowired
    KnPipaymentchargeRepo knPipaymentchargeRepo;

    @Autowired
    KnGrBilldependencyRepo knGrBilldependencyRepo;

    @Autowired
    KnPiHsCodeRepo knPiHsCodeRepo;

    @Transactional
    public GrPi grPiSingle(GrPi data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knPiRepo, data);
        }
        
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knPiRepo, data);
        }
        
        if (data.GR_PIBOOKING != null) {
            data.GR_PIBOOKING = modelService.saveDtls(knPibookingRepo, data, data.GR_PIBOOKING);
        }
        
//        if (data.GR_PISUGGESTEDLC != null) {
//            data.GR_PISUGGESTEDLC = modelService.saveDtls(knPisuggestedlcRepo, data, data.GR_PISUGGESTEDLC);
//        }

        if (data.GR_PISUGGBUDGET != null) {
            data.GR_PISUGGBUDGET = modelService.saveDtls(knPisuggbudgetRepo, data, data.GR_PISUGGBUDGET);
        }
        
        if (data.GR_PIPAYMENTCHARGE != null) {
            data.GR_PIPAYMENTCHARGE = modelService.saveDtls(knPipaymentchargeRepo, data, data.GR_PIPAYMENTCHARGE);
        }
        
        if (data.GR_BILLDEPENDENCY != null) {
            data.GR_BILLDEPENDENCY = modelService.saveDtls(knGrBilldependencyRepo, data, data.GR_BILLDEPENDENCY);
        }
        
//        if (data.GR_PI_HS_CODE != null) {
//            data.GR_PI_HS_CODE = modelService.saveDtls(knPiHsCodeRepo, data, data.GR_PI_HS_CODE);
//        }

        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knPiRepo.deleteById(data.pickNo());
        }
        return data;
    }
}
