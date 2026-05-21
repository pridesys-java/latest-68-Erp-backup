package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.SlPi;
import com.pridesyserp.kn.jpa.repo.KnPiRepo;
import com.pridesyserp.kn.jpa.entity.SlTermsetup;
import com.pridesyserp.kn.jpa.repo.KnTermsetupRepo;
import com.pridesyserp.kn.jpa.entity.SlPiterm;
import com.pridesyserp.kn.jpa.repo.KnPitermRepo;
import com.pridesyserp.kn.jpa.repo.KnSlPiRepo;
//#IMPORT_SECTION#




@Service
public class KN1410Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnSlPiRepo knSlPiRepo;

    @Transactional
    public SlPi slPiSingle(SlPi data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knSlPiRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knSlPiRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knSlPiRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    KnTermsetupRepo knTermsetupRepo;

    @Transactional
    public List<SlTermsetup> slTermsetupList(List<SlTermsetup> data) {
        return modelService.saveDtls(knTermsetupRepo, data);
    }

        @Autowired
    KnPitermRepo knPitermRepo;

    @Transactional
    public List<SlPiterm> slPitermList(List<SlPiterm> data) {
        return modelService.saveDtls(knPitermRepo, data);
    }

    //#API_SECTION#



} 
