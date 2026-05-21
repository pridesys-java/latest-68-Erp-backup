/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.GrOrderacc;
import com.pridesyserp.kn.jpa.entity.GrOrderaccsizedtl;
import com.pridesyserp.kn.jpa.repo.KnOrderaccsizedtlRepo;
import com.pridesyserp.kn.jpa.repo.knOrderaccRepo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Service
public class KN1003Service {
    
    @Autowired
    ModelService modelService;

    @Autowired
    knOrderaccRepo knOrderaccRepo;

    @Autowired
    KnOrderaccsizedtlRepo KnOrderaccsizedtlRepo;

    @Transactional
    public List<GrOrderacc> grOrderaccList(List<GrOrderacc> data) {
        return modelService.saveDtls(knOrderaccRepo, data);
    }

    @Transactional
    public List<GrOrderaccsizedtl> grOrderaccSizedtlList(List<GrOrderaccsizedtl> data) {
        return modelService.saveDtls(KnOrderaccsizedtlRepo, data);
    }
    
}
