package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetval;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetvalRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetvaldtlRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderbudget;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetdtlSize;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetdtlSizeRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetdtlPo;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetdtlPoRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetdtlSize;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgetdtlSizeRepo;
//#IMPORT_SECTION#






@Service
public class GR1234Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrOrderbudgetvalRepo grOrderbudgetvalRepo;

    @Autowired
    GrOrderbudgetvaldtlRepo grOrderbudgetvaldtlRepo;

    @Transactional
    public GrOrderbudgetval grOrderbudgetvalSingle(GrOrderbudgetval data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grOrderbudgetvalRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grOrderbudgetvalRepo, data);
        }
        if(data.GR_ORDERBUDGETVALDTL != null){
            data.GR_ORDERBUDGETVALDTL = modelService.saveDtls(grOrderbudgetvaldtlRepo, data, data.GR_ORDERBUDGETVALDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grOrderbudgetvalRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    GrOrderbudgetRepo grOrderbudgetRepo;

    @Transactional
    public GrOrderbudget grOrderbudgetSingle(GrOrderbudget data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grOrderbudgetRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grOrderbudgetRepo, data);
        }
        if(data.GR_ORDERBUDGETVAL != null){
            data.GR_ORDERBUDGETVAL = modelService.saveDtls(grOrderbudgetvalRepo, data, data.GR_ORDERBUDGETVAL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grOrderbudgetRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    GrOrderbudgetdtlSizeRepo grOrderbudgetdtlSizeRepo;

    @Transactional
    public GrOrderbudgetdtlSize grOrderbudgetdtlSizeSingle(GrOrderbudgetdtlSize data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grOrderbudgetdtlSizeRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grOrderbudgetdtlSizeRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grOrderbudgetdtlSizeRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    GrOrderbudgetdtlPoRepo grOrderbudgetdtlPoRepo;

    @Transactional
    public List<GrOrderbudgetdtlPo> grOrderbudgetdtlPoList(List<GrOrderbudgetdtlPo> data) {
        return modelService.saveDtls(grOrderbudgetdtlPoRepo, data);
    }

        @Transactional
    public List<GrOrderbudgetdtlSize> grOrderbudgetdtlSizeList(List<GrOrderbudgetdtlSize> data) {
        return modelService.saveDtls(grOrderbudgetdtlSizeRepo, data);
    }

    //#API_SECTION#





} 
