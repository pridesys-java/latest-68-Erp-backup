package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.GrCommPo;
import com.pridesyserp.kn.jpa.repo.KnCommPoRepo;
import com.pridesyserp.kn.jpa.repo.KnCommPodtlRepo;
import com.pridesyserp.kn.jpa.entity.GrCommPosizedtl;
import com.pridesyserp.kn.jpa.repo.KnCommPosizedtlRepo;
//#IMPORT_SECTION#



@Service
public class KN1412Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnCommPoRepo knCommPoRepo;

    @Autowired
    KnCommPodtlRepo knCommPodtlRepo;

    @Transactional
    public GrCommPo grCommPoSingle(GrCommPo data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knCommPoRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knCommPoRepo, data);
        }
        if(data.GR_COMM_PODTL != null){
            data.GR_COMM_PODTL = modelService.saveDtls(knCommPodtlRepo, data, data.GR_COMM_PODTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knCommPoRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    KnCommPosizedtlRepo knCommPosizedtlRepo;

    @Transactional
    public List<GrCommPosizedtl> grCommPosizedtlList(List<GrCommPosizedtl> data) {
        return modelService.saveDtls(knCommPosizedtlRepo, data);
    }

    //#API_SECTION#


} 
