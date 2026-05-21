package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;

import com.pridesyserp.kn.jpa.entity.InItemcomposition;
import com.pridesyserp.kn.jpa.repo.KnItemcompositionRepo;
import com.pridesyserp.kn.jpa.entity.InItem;
import com.pridesyserp.kn.jpa.repo.KnItemRepo;
import com.pridesyserp.kn.jpa.repo.KnItemConsumptionRepo;
import com.pridesyserp.kn.jpa.repo.KnStoreitemRepo;
import com.pridesyserp.kn.jpa.repo.KnWastPcCalRepo;
import com.pridesyserp.kn.jpa.repo.KnSetupProcessRepo;
import com.pridesyserp.kn.jpa.repo.KnItemWiseProcessRepo;
import com.pridesyserp.kn.jpa.repo.KnItemsourceRepo;
//#IMPORT_SECTION#


@Service
public class KN1404Service {

    @Autowired
    ModelService modelService;

    @Autowired
    KnItemcompositionRepo knItemcompositionRepo;

    @Autowired
    KnItemRepo knItemRepo;

    @Autowired
    KnItemConsumptionRepo knItemConsumptionRepo;

    @Autowired
    KnStoreitemRepo knStoreitemRepo;

    @Autowired
    KnWastPcCalRepo knWastPcCalRepo;

    @Autowired
    KnSetupProcessRepo knSetupProcessRepo;

    @Autowired
    KnItemWiseProcessRepo knItemWiseProcessRepo;

    @Autowired
    KnItemsourceRepo knItemsourceRepo;

    @Transactional
    public List<InItemcomposition> inItemcompositionList(List<InItemcomposition> data) {
        return modelService.saveDtls(knItemcompositionRepo, data);
    }

    @Transactional
    public InItem inItemSingle(InItem data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knItemRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knItemRepo, data);
        }
        if (data.IN_ITEM_CONSUMPTION != null) {
            data.IN_ITEM_CONSUMPTION = modelService.saveDtls(knItemConsumptionRepo, data, data.IN_ITEM_CONSUMPTION);
        }
        if (data.IN_STOREITEM != null) {
            data.IN_STOREITEM = modelService.saveDtls(knStoreitemRepo, data, data.IN_STOREITEM);
        }
        if (data.IN_WAST_PC_CAL != null) {
            data.IN_WAST_PC_CAL = modelService.saveDtls(knWastPcCalRepo, data, data.IN_WAST_PC_CAL);
        }
        if (data.PR_SETUP_PROCESS != null) {
            data.PR_SETUP_PROCESS = modelService.saveDtls(knSetupProcessRepo, data, data.PR_SETUP_PROCESS);
        }
        if (data.IN_ITEM_WISE_PROCESS != null) {
            data.IN_ITEM_WISE_PROCESS = modelService.saveDtls(knItemWiseProcessRepo, data, data.IN_ITEM_WISE_PROCESS);
        }
        if (data.IN_ITEMSOURCE != null) {
            data.IN_ITEMSOURCE = modelService.saveDtls(knItemsourceRepo, data, data.IN_ITEMSOURCE);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knItemRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#


} 
