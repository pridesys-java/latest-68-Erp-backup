package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrBookingtermstemplate;
import com.pridesyserp.gr.jpa.repo.GrBookingtermstemplateRepo;
import com.pridesyserp.gr.jpa.repo.GrBookingtermstemplatedtlRepo;
import com.pridesyserp.gr.jpa.entity.GrBookingterms;
import com.pridesyserp.gr.jpa.repo.GrBookingtermsRepo;
//#IMPORT_SECTION#



@Service
public class GR1326Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrBookingtermstemplateRepo grBookingtermstemplateRepo;

    @Autowired
    GrBookingtermstemplatedtlRepo grBookingtermstemplatedtlRepo;

    @Transactional
    public GrBookingtermstemplate grBookingtermstemplateSingle(GrBookingtermstemplate data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grBookingtermstemplateRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grBookingtermstemplateRepo, data);
        }
        if(data.GR_BOOKINGTERMSTEMPLATEDTL != null){
            data.GR_BOOKINGTERMSTEMPLATEDTL = modelService.saveDtls(grBookingtermstemplatedtlRepo, data, data.GR_BOOKINGTERMSTEMPLATEDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grBookingtermstemplateRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    GrBookingtermsRepo grBookingtermsRepo;

    @Transactional
    public List<GrBookingterms> grBookingtermsList(List<GrBookingterms> data) {
        return modelService.saveDtls(grBookingtermsRepo, data);
    }

    //#API_SECTION#


} 
