package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrOrderaccsizedtl;
import com.pridesyserp.gr.jpa.repo.GrOrderaccsizedtlRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderacc;
import com.pridesyserp.gr.jpa.repo.GrOrderaccRepo;
//#IMPORT_SECTION#



@Service
public class GR1349Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrOrderaccsizedtlRepo grOrderaccsizedtlRepo;

    @Transactional
    public List<GrOrderaccsizedtl> grOrderaccsizedtlList(List<GrOrderaccsizedtl> data) {
        return modelService.saveDtls(grOrderaccsizedtlRepo, data);
    }

        @Autowired
    GrOrderaccRepo grOrderaccRepo;

    @Transactional
    public List<GrOrderacc> grOrderaccList(List<GrOrderacc> data) {
        return modelService.saveDtls(grOrderaccRepo, data);
    }

    //#API_SECTION#


} 
