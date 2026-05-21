package com.pridesyserp.ap.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ap.jpa.entity.AcBudget;
import com.pridesyserp.ap.jpa.repo.AcBudgetRepo;
import com.pridesyserp.ap.jpa.repo.AcBudgetdtlRepo;
import com.pridesyserp.ap.model.ApiJson;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author rajuan
 */
@Service
public class AP1002Service {

    @Autowired
    SpRepo spRepo;
    @Autowired
    ModelService modelService;

    public String getApiJson(Map<String, Object> params) {

        Map<String, Object> data = spRepo.callFunctionMap("FG_AP1002_AP_SUBMENUOBJ_LIST", params);
        return ParserUtils.getString(data, "DA");
    }

    public ApiJson formatApiJson(Map<String, Object> params) {

        try {
            Map<String, Object> data = spRepo.callFunctionMap("FG_AP1002_AP_SUBMENUOBJ_LIST", params);

            ApiJson apiJson = new ObjectMapper().convertValue(ParserUtils.getString(data, "DA"), ApiJson.class);

            System.out.println("OBJECT_NAME: " + apiJson.OBJECT_NAME);

            return apiJson;
        } catch (Exception ex) {

            Logger.getLogger(AP1002Service.class.getName()).log(Level.SEVERE, null, ex);
            return new ApiJson();
        }
    }

    @Autowired
    AcBudgetRepo acBudgetRepo;

    @Autowired
    AcBudgetdtlRepo acBudgetdtlRepo;

    @Transactional
    public AcBudget saveBudget(AcBudget data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(acBudgetRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(acBudgetRepo, data);
        }
        if (data.AC_BUDGETDTL != null) {  // if error, add @Transient public List<ChildModel> DTL_LIST; in master model
            data.AC_BUDGETDTL = modelService.saveDtls(acBudgetdtlRepo, data, data.AC_BUDGETDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            acBudgetRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
