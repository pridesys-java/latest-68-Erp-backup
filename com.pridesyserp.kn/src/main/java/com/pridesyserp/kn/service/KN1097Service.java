package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.GrBookingacc;
import com.pridesyserp.kn.jpa.repo.KnBookingaccRepo;
import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.jpa.repo.KnBookingRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingitemRepo;
import com.pridesyserp.kn.jpa.entity.GrBookingaccdtl;
import com.pridesyserp.kn.jpa.repo.KnBookingaccdtlRepo;
import com.pridesyserp.kn.jpa.entity.GrBookingorder;
import com.pridesyserp.kn.jpa.repo.KnBookingorderRepo;
//#IMPORT_SECTION#





@Service
public class KN1097Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnBookingaccRepo knBookingaccRepo;

    @Transactional
    public List<GrBookingacc> grBookingaccList(List<GrBookingacc> data) {
        return modelService.saveDtls(knBookingaccRepo, data);
    }

        @Autowired
    KnBookingRepo knBookingRepo;

    @Autowired
    KnBookingitemRepo knBookingitemRepo;

    @Transactional
    public KnGrBooking grBookingSingle(KnGrBooking data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knBookingRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knBookingRepo, data);
        }
        if(data.GR_BOOKINGITEM != null){
            data.GR_BOOKINGITEM = modelService.saveDtls(knBookingitemRepo, data, data.GR_BOOKINGITEM);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knBookingRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    KnBookingaccdtlRepo knBookingaccdtlRepo;

    @Transactional
    public List<GrBookingaccdtl> grBookingaccdtlList(List<GrBookingaccdtl> data) {
        return modelService.saveDtls(knBookingaccdtlRepo, data);
    }

        @Autowired
    KnBookingorderRepo knBookingorderRepo;

    @Transactional
    public List<GrBookingorder> grBookingorderList(List<GrBookingorder> data) {
        return modelService.saveDtls(knBookingorderRepo, data);
    }

    //#API_SECTION#




} 
