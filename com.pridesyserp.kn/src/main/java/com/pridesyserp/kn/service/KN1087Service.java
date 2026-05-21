package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.GrOrderaccsizedtl;
import com.pridesyserp.kn.jpa.repo.KnOrderaccsizedtlRepo;
//#IMPORT_SECTION#


@Service
public class KN1087Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnOrderaccsizedtlRepo knOrderaccsizedtlRepo;

    @Transactional
    public List<GrOrderaccsizedtl> grOrderaccsizedtlList(List<GrOrderaccsizedtl> data) {
        return modelService.saveDtls(knOrderaccsizedtlRepo, data);
    }

    //#API_SECTION#

} 
