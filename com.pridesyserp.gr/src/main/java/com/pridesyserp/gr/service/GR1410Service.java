package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrSmptype;
import com.pridesyserp.gr.jpa.repo.GrSmptypeRepo;
//#IMPORT_SECTION#


@Service
public class GR1410Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrSmptypeRepo grSmptypeRepo;

    @Transactional
    public List<GrSmptype> grSmptypeList(List<GrSmptype> data) {
        return modelService.saveDtls(grSmptypeRepo, data);
    }

    //#API_SECTION#

} 
