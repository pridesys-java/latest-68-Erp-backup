package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.GrDyeingjob;
import com.pridesyserp.kn.jpa.repo.KnDyeingjobRepo;
import com.pridesyserp.kn.jpa.repo.KnDyeingjobdtlRepo;
import com.pridesyserp.kn.jpa.repo.KnDyeingjobprocessRepo;
//#IMPORT_SECTION#


@Service
public class KN1373Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnDyeingjobRepo knDyeingjobRepo;

    @Autowired
    KnDyeingjobdtlRepo knDyeingjobdtlRepo;

    @Autowired
    KnDyeingjobprocessRepo knDyeingjobprocessRepo;

    @Transactional
    public GrDyeingjob grDyeingjobSingle(GrDyeingjob data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knDyeingjobRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knDyeingjobRepo, data);
        }
        if(data.GR_DYEINGJOBDTL != null){
            data.GR_DYEINGJOBDTL = modelService.saveDtls(knDyeingjobdtlRepo, data, data.GR_DYEINGJOBDTL);
        }
        if(data.GR_DYEINGJOBPROCESS != null){
            data.GR_DYEINGJOBPROCESS = modelService.saveDtls(knDyeingjobprocessRepo, data, data.GR_DYEINGJOBPROCESS);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knDyeingjobRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
