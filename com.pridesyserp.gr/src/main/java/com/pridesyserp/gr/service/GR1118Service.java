package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrOurRef;
import com.pridesyserp.gr.jpa.repo.GrOurRefRepo;
//#IMPORT_SECTION#


@Service
public class GR1118Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrOurRefRepo grOurRefRepo;

    @Transactional
    public List<GrOurRef> grOurRefList(List<GrOurRef> data) {
        return modelService.saveDtls(grOurRefRepo, data);
    }

    //#API_SECTION#

} 
