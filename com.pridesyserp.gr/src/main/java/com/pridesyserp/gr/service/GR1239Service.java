package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrProjectionfab;
import com.pridesyserp.gr.jpa.repo.GrProjectionfabRepo;
//#IMPORT_SECTION#


@Service
public class GR1239Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrProjectionfabRepo grProjectionfabRepo;

    @Transactional
    public List<GrProjectionfab> grProjectionfabList(List<GrProjectionfab> data) {
        return modelService.saveDtls(grProjectionfabRepo, data);
    }

    //#API_SECTION#

} 
