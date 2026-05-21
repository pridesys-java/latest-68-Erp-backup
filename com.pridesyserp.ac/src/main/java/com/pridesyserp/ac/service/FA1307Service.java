package com.pridesyserp.ac.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.ac.jpa.entity.AcInItemCategory;
import com.pridesyserp.ac.jpa.repo.FaInItemCategoryRepoOld;

@Service
public class FA1307Service {

    @Autowired
    ModelService modelService;

    @Autowired
    FaInItemCategoryRepoOld faInItemCategoryRepo;

    @Transactional
    public AcInItemCategory saveInItemCategory(AcInItemCategory data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(faInItemCategoryRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(faInItemCategoryRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            faInItemCategoryRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
