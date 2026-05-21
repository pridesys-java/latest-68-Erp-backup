/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.jpa.entity.GrBookingacc;
import com.pridesyserp.kn.jpa.entity.GrBookingaccdtl;
import com.pridesyserp.kn.jpa.entity.GrBookingorder;
import com.pridesyserp.kn.jpa.repo.KnBookingRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingaccRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingaccdtlRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingitemRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingorderRepo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Service
public class KN1006Service {
    
    @Autowired
    ModelService modelService;

    @Autowired
    KnBookingRepo KnBookingRepo;

    @Autowired
    KnBookingitemRepo KnBookingitemRepo;

    @Autowired
    KnBookingorderRepo KnBookingorderRepo;

    @Autowired
    KnBookingaccRepo KnBookingaccRepo;

    @Autowired
    KnBookingaccdtlRepo KnBookingaccdtlRepo;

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
    public List<GrBookingaccdtl> grOrderaccdtlList(List<GrBookingaccdtl> data) {
        return modelService.saveDtls(KnBookingaccdtlRepo, data);
    }

    @Transactional
    public List<GrBookingacc> grBookingaccList(List<GrBookingacc> data) {
        return modelService.saveDtls(KnBookingaccRepo, data);
    }
    
}
