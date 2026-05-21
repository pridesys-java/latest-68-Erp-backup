package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.GrOrderbudgetcost;
import com.pridesyserp.kn.jpa.repo.KnOrderbudgetCostRepo;
import com.pridesyserp.kn.jpa.entity.GrOrderbudgetcostdtl;
import com.pridesyserp.kn.jpa.repo.KnOrderbudgetcostdtlRepo;
//#IMPORT_SECTION#



@Service
public class KN1073Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnOrderbudgetCostRepo knOrderbudgetCostRepo;

    @Transactional
    public List<GrOrderbudgetcost> grOrderbudgetCostList(List<GrOrderbudgetcost> data) {
        return modelService.saveDtls(knOrderbudgetCostRepo, data);
    }

        @Autowired
    KnOrderbudgetcostdtlRepo knOrderbudgetcostdtlRepo;

    @Transactional
    public List<GrOrderbudgetcostdtl> grOrderbudgetcostdtlList(List<GrOrderbudgetcostdtl> data) {
        return modelService.saveDtls(knOrderbudgetcostdtlRepo, data);
    }

    //#API_SECTION#


} 
