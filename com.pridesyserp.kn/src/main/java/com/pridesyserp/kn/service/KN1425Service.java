package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.GrCmCosting;
import com.pridesyserp.kn.jpa.repo.KnCmCostingRepo;
//#IMPORT_SECTION#


@Service
public class KN1425Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnCmCostingRepo knCmCostingRepo;

    @Transactional
    public List<GrCmCosting> grCmCostingList(List<GrCmCosting> data) {
        return modelService.saveDtls(knCmCostingRepo, data);
    }

    //#API_SECTION#

} 
