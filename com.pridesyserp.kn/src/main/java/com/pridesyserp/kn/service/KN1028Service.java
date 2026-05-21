package com.pridesyserp.kn.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.GrProjectionfab;
import com.pridesyserp.kn.jpa.repo.KnProjectionfabRepo;

import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 


@Service
public class KN1028Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnProjectionfabRepo knProjectionfabRepo;

    @Transactional
    public List<GrProjectionfab> grProjectionfabList(List<GrProjectionfab> data) {
        return modelService.saveDtls(knProjectionfabRepo, data);
    }


} 
