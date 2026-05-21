package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrInquiryactivity;
import com.pridesyserp.gr.jpa.repo.GrInquiryactivityRepo;
//#IMPORT_SECTION#


@Service
public class GR1458Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrInquiryactivityRepo grInquiryactivityRepo;

    @Transactional
    public List<GrInquiryactivity> grInquiryactivityList(List<GrInquiryactivity> data) {
        return modelService.saveDtls(grInquiryactivityRepo, data);
    }

    //#API_SECTION#

} 
