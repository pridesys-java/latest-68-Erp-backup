package com.pridesyserp.ac.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.ac.jpa.entity.AcInItem;
import com.pridesyserp.ac.jpa.repo.AcItemRepo;
import com.pridesyserp.ac.jpa.repo.AcStoreitemRepo;
import com.pridesyserp.ac.jpa.entity.AcInItemBuAcc;
import com.pridesyserp.ac.jpa.repo.AcItemBuAccRepo;


@Service
public class FA1306Service {

    @Autowired
    ModelService modelService;

        @Autowired
    AcItemRepo acItemRepo;

    @Autowired
    AcStoreitemRepo acStoreitemRepo;

    @Transactional
    public AcInItem inItemFaSingle( AcInItem data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(acItemRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(acItemRepo, data);
        }
        if(data.IN_STOREITEM != null){
            data.IN_STOREITEM = modelService.saveDtls(acStoreitemRepo, data, data.IN_STOREITEM);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            acItemRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    AcItemBuAccRepo inItemBuAccRepo;

    @Transactional
    public List<AcInItemBuAcc> faSaveInItemBuAcc(List<AcInItemBuAcc> data) {
        return modelService.saveDtls(inItemBuAccRepo, data);
    }

    //#API_SECTION#


} 
