package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.jpa.entity.*;
import com.pridesyserp.ac.jpa.repo.InPurcontractLoanRepo;
import com.pridesyserp.ac.jpa.repo.AcSlBillcollectionDistRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class AC1123ServiceImpl implements AC1123Service {

    private final AuthService authService;
    private final ModelService modelService;
    private final InPurcontractLoanRepo masterRepo;
    private final AcSlBillcollectionDistRepo dtlRepo;
    private final CommonService commonService;

    @Override
    @Transactional
    public Map<String, Object> saveInPurcontractLoan(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, InPurcontractLoan.class);
        ObjectMapper objectMapper = new ObjectMapper();
        InPurcontractLoan master = objectMapper.convertValue(masterData, InPurcontractLoan.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            master = modelService.bindAccessInfoWithNoWhenInsert(master);
            master = modelService.save(masterRepo, master);

            request.put(commonService.getPkName(InPurcontractLoan.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {

            java.util.Date now = new java.util.Date();
            SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            String formattedDate = formatter.format(now);

            master.SS_MODIFIER = authService.getUserNo();
            master.SS_MODIFIED_ON = formattedDate.toString();

            masterData.put("SS_MODIFIER", master.SS_MODIFIER);
            masterData.put("SS_MODIFIED_ON", master.SS_MODIFIED_ON);

            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurcontractLoan.class, masterData);

            request.put("SS_MODIFIER", master.SS_MODIFIER);
            request.put("SS_MODIFIED_ON", master.SS_MODIFIED_ON);

        }

        if (request.get("slBillcollectionDist") != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master, (List<Map<String, Object>>) request.get("slBillcollectionDist"), SlBillcollectionDist.class);

            request.put("slBillcollectionDist", dtlList);
        }

        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        }

        return request;
    }


}
