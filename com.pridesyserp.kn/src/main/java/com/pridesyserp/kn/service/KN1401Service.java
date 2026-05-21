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
import com.pridesyserp.kn.jpa.repo.KnItemcolorgroupRepo;
import com.pridesyserp.kn.jpa.repo.KnStoreitemRepo;
import com.pridesyserp.kn.jpa.repo.KnItemsourceRepo;
import com.pridesyserp.kn.jpa.repo.KnItemWiseProcessRepo;
import com.pridesyserp.kn.jpa.entity.InWastPcCal;
import com.pridesyserp.kn.jpa.repo.KnWastPcCalRepo;
import com.pridesyserp.kn.jpa.entity.InItem;
import com.pridesyserp.kn.jpa.repo.KnItemRepo;
import com.pridesyserp.kn.jpa.repo.KnItemConsumptionRepo;
import com.pridesyserp.kn.jpa.entity.InItemConsumption;
import com.pridesyserp.kn.jpa.repo.KnItemConsumptionRepo;
import com.pridesyserp.kn.jpa.entity.InItem;
import com.pridesyserp.kn.jpa.repo.KnItemRepo;
//#IMPORT_SECTION#

@Service
public class KN1401Service {

    @Autowired
    ModelService modelService;

    @Autowired
    KnItemcompositionRepo knItemcompositionRepo;

    @Autowired
    KnItemRepo knItemRepo;

    @Autowired
    KnItemcolorgroupRepo knItemcolorgroupRepo;

    @Autowired
    KnStoreitemRepo knStoreitemRepo;

    @Autowired
    KnItemsourceRepo knItemsourceRepo;

    @Autowired
    KnItemWiseProcessRepo knItemWiseProcessRepo;

    @Autowired
    KnWastPcCalRepo knWastPcCalRepo;

    @Autowired
    KnItemConsumptionRepo knItemConsumptionRepo;

    @Transactional
    public List<InItemcomposition> inItemcompositionList(List<InItemcomposition> data) {
        return modelService.saveDtls(knItemcompositionRepo, data);
    }

    @Transactional
    public List<InWastPcCal> inWastPcCalList(List<InWastPcCal> data) {
        return modelService.saveDtls(knWastPcCalRepo, data);
    }

    @Transactional
    public List<InItemConsumption> inItemConsumptionList(List<InItemConsumption> data) {
        return modelService.saveDtls(knItemConsumptionRepo, data);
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
        if (data.IN_ITEMCOLORGROUP != null) {
            data.IN_ITEMCOLORGROUP = modelService.saveDtls(knItemcolorgroupRepo, data, data.IN_ITEMCOLORGROUP);
        }
        if (data.IN_ITEMSOURCE != null) {
            data.IN_ITEMSOURCE = modelService.saveDtls(knItemsourceRepo, data, data.IN_ITEMSOURCE);
        }
        if (data.IN_STOREITEM != null) {
            data.IN_STOREITEM = modelService.saveDtls(knStoreitemRepo, data, data.IN_STOREITEM);
        }
        if (data.IN_ITEM_WISE_PROCESS != null) {
            data.IN_ITEM_WISE_PROCESS = modelService.saveDtls(knItemWiseProcessRepo, data, data.IN_ITEM_WISE_PROCESS);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knItemRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
