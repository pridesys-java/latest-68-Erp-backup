package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;

import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.jpa.repo.KnBookingRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingitemRepo;
import com.pridesyserp.kn.jpa.entity.GrBookingorder;
import com.pridesyserp.kn.jpa.repo.KnBookingorderRepo;
import com.pridesyserp.kn.jpa.entity.GrBookingfabyarn;
import com.pridesyserp.kn.jpa.repo.KnBookingfabyarnRepo;
import com.pridesyserp.kn.jpa.entity.GrBookingorder;
import com.pridesyserp.kn.jpa.repo.KnBookingorderRepo;
import com.pridesyserp.kn.jpa.entity.GrBookingfabyarn;
import com.pridesyserp.kn.jpa.repo.KnBookingfabyarnRepo;
//#IMPORT_SECTION#

@Service
public class KN1004Service {

    @Autowired
    ModelService modelService;

    @Autowired
    KnBookingRepo knBookingRepo;

    @Autowired
    KnBookingitemRepo knBookingitemRepo;

    @Autowired
    KnBookingorderRepo knBookingorderRepo;

    @Autowired
    KnBookingfabyarnRepo knBookingfabyarnRepo;

    @Transactional
    public KnGrBooking grBookingSingle(KnGrBooking data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knBookingRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knBookingRepo, data);
        }
        if (data.GR_BOOKINGITEM != null) {
            data.GR_BOOKINGITEM = modelService.saveDtls(knBookingitemRepo, data, data.GR_BOOKINGITEM);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knBookingRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public List<GrBookingorder> grBookingorderList(List<GrBookingorder> data) {
        return modelService.saveDtls(knBookingorderRepo, data);
    }

    @Transactional
    public List<GrBookingfabyarn> grBookingfabyarnList(List<GrBookingfabyarn> data) {
        return modelService.saveDtls(knBookingfabyarnRepo, data);
    }

    //#API_SECTION#
}
