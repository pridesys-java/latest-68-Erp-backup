package com.pridesyserp.pr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.pr.jpa.entity.PrCostingReq;
import com.pridesyserp.pr.jpa.repo.PrCostingReqRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PR1049Service {

    private final ModelService modelService;
    private final PrCostingReqRepo masterRepo;
    private final CommonService commonService;
    private final SpRepo spRepo;

    @Transactional
    public Map<String, Object> savePrCostingReq(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, PrCostingReq.class);
        ObjectMapper objectMapper = new ObjectMapper();
        PrCostingReq master = objectMapper.convertValue(masterData, PrCostingReq.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {


            master = modelService.bindAccessInfoWithNoWhenInsert(master);
            Map<String,Object> param = new HashMap<>();
            param.put("P_TABLE", "PR_COSTING_REQ");
            param.put("P_COLUMNN", "COSTING_REQ_ID");
            param.put("P_DATE", master.REQ_DATE);
            param.put("P_PARENT_NO", null);
            param.put("P_PARENT_COLUMN", null);
            param.put("P_STATIC_PREFIX", null);

            String id = spRepo.callFunctionString("FG_SA_COMM_ID_GENERATE", param);

            master.COSTING_REQ_ID = id;
            master = modelService.save(masterRepo, master);

            request.put(commonService.getPkName(PrCostingReq.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
            request.put("COSTING_REQ_ID", master.COSTING_REQ_ID);

        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), PrCostingReq.class, masterData);
        }

        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        }
        return request;

    }


}
