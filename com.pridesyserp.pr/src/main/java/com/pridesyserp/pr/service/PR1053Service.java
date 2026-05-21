package com.pridesyserp.pr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.pr.jpa.entity.PrFabCost;
import com.pridesyserp.pr.jpa.entity.PrFabCostdtl;
import com.pridesyserp.pr.jpa.entity.PrFabRawitem;
import com.pridesyserp.pr.jpa.repo.PrFabCostRepo;
import com.pridesyserp.pr.jpa.repo.PrFabCostdtlRepo;
import com.pridesyserp.pr.jpa.repo.PrFabRawitemRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PR1053Service {

    private final ModelService modelService;
    private final PrFabCostRepo masterRepo;
    private final PrFabCostdtlRepo dtlRepo;
    private final PrFabRawitemRepo rawItemRepo;
    private final CommonService commonService;
    private final SpRepo spRepo;

    @Transactional
    public Map<String, Object> savePrFabCost(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, PrFabCost.class);
        ObjectMapper objectMapper = new ObjectMapper();
        PrFabCost master = objectMapper.convertValue(masterData, PrFabCost.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            master = modelService.bindAccessInfoWithNoWhenInsert(master);

            Map<String,Object> param = new HashMap<>();
            param.put("P_TABLE", "PR_FAB_COST");
            param.put("P_COLUMNN", "FAB_COST_ID");
            param.put("P_DATE", master.COST_DATE);
            param.put("P_PARENT_NO", null);
            param.put("P_PARENT_COLUMN", null);
            param.put("P_STATIC_PREFIX", null);

            String id = spRepo.callFunctionString("FG_SA_COMM_ID_GENERATE", param);

            master.FAB_COST_ID = id;
            master = modelService.save(masterRepo, master);

            request.put(commonService.getPkName(PrFabCost.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
            request.put("FAB_COST_ID", master.FAB_COST_ID);

        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrFabCost.class, masterData);
        }

        if (request.get("PR_FAB_COSTDTL") != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
                    (List<Map<String, Object>>) request.get("PR_FAB_COSTDTL"), PrFabCostdtl.class);

            request.put("PR_FAB_COSTDTL", dtlList);
        }

        if (request.get("PR_FAB_RAWITEM") != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(rawItemRepo, master,
                    (List<Map<String, Object>>) request.get("PR_FAB_RAWITEM"), PrFabRawitem.class);

            request.put("PR_FAB_RAWITEM", dtlList);
        }

        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        }
        return request;

    }


}
