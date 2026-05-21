package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrCommercialCostSlab;
import com.pridesyserp.gr.jpa.repo.GrCommercialCostSlabRepo;
//#IMPORT_SECTION#


@Service
public class GR1198Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrCommercialCostSlabRepo grCommercialCostSlabRepo;

    @Transactional
    public List<GrCommercialCostSlab> grCommercialCostSlabList(List<GrCommercialCostSlab> data) {
        return modelService.saveDtls(grCommercialCostSlabRepo, data);
    }

    //#API_SECTION#

} 
