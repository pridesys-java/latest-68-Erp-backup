package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrOrderaccsizedtl;
import com.pridesyserp.gr.jpa.repo.GrOrderaccsizedtlRepo;
//#IMPORT_SECTION#


@Service
public class GR1352Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrOrderaccsizedtlRepo grOrderaccsizedtlRepo;

    @Transactional
    public List<GrOrderaccsizedtl> grOrderaccsizedtlList(List<GrOrderaccsizedtl> data) {
        return modelService.saveDtls(grOrderaccsizedtlRepo, data);
    }

    //#API_SECTION#

} 
