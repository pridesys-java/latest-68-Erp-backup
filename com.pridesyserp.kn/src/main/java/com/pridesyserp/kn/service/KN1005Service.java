/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.jpa.entity.GrBookingFab;
import com.pridesyserp.kn.jpa.entity.GrBookingorder;
import com.pridesyserp.kn.jpa.entity.GrPreBookingorder;
import com.pridesyserp.kn.jpa.entity.GrPreBookingfab;
import com.pridesyserp.kn.jpa.repo.KnBookingFabRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingitemRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingorderRepo;
import com.pridesyserp.kn.jpa.repo.KnPreBookingfabRepo;
import com.pridesyserp.kn.jpa.repo.KnPreBookingorderRepo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Service
public class KN1005Service {
    
    @Autowired
    ModelService modelService;

    @Autowired
    KnBookingRepo KnBookingRepo;

    @Autowired
    KnBookingitemRepo KnBookingitemRepo;

    @Autowired
    KnBookingorderRepo KnBookingorderRepo;

    @Autowired
    KnBookingFabRepo KnBookingFabRepo;


    @Transactional
    public KnGrBooking grBookingSingle(KnGrBooking data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(KnBookingRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(KnBookingRepo, data);
        }
        if (data.GR_BOOKINGITEM != null) {
            data.GR_BOOKINGITEM = modelService.saveDtls(KnBookingitemRepo, data, data.GR_BOOKINGITEM);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            KnBookingRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public List<GrBookingorder> grBookingorderList(List<GrBookingorder> data) {
        return modelService.saveDtls(KnBookingorderRepo, data);
    }

    @Transactional
    public List<GrBookingFab> grBookingfabList(List<GrBookingFab> data) {
        return modelService.saveDtls(KnBookingFabRepo, data);
    }
    
    @Autowired
    KnPreBookingorderRepo knPreBookingorderRepo;

    @Transactional
    public GrPreBookingorder grPreBookingorderSingle(GrPreBookingorder data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knPreBookingorderRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knPreBookingorderRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knPreBookingorderRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Transactional
    public List<GrPreBookingorder> grPreBookingorderList(List<GrPreBookingorder> data) {
        return modelService.saveDtls(knPreBookingorderRepo, data);
    }

        @Autowired
    KnPreBookingfabRepo knPreBookingfabRepo;

    @Transactional
    public List<GrPreBookingfab> grPreBookinfabList(List<GrPreBookingfab> data) {
        return modelService.saveDtls(knPreBookingfabRepo, data);
    }

    //#API_SECTION#



}
