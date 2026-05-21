/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.jpa.entity.AcBudgetPayment;
import com.pridesyserp.ac.jpa.entity.AcBudgetPaymentDtl;
import com.pridesyserp.ac.jpa.repo.AcBudgetPaymentDtlRepo;
import com.pridesyserp.ac.jpa.repo.AcBudgetPaymentRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AC1329Service {

    private final ModelService modelService;
    private final AcBudgetPaymentRepo masterRepo;
    private final AcBudgetPaymentDtlRepo dtlRepo;
    private final CommonService commonService;

    @Transactional
	public Map<String, Object> saveAcBudgetPayment(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, AcBudgetPayment.class);
		ObjectMapper objectMapper = new ObjectMapper();
        AcBudgetPayment master = objectMapper.convertValue(masterData, AcBudgetPayment.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master.BUDGET_PAYMENT_ID = "BUD-PAY-"+master.BUDGET_PAYMENT_NO;
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(AcBudgetPayment.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("BUDGET_PAYMENT_ID", master.BUDGET_PAYMENT_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), AcBudgetPayment.class, masterData);
		}

		if (request.get("BUDGET_PAYMENTDTL") != null) {

			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master, (List<Map<String, Object>>) request.get("BUDGET_PAYMENTDTL"),
                    AcBudgetPaymentDtl.class);

			request.put("BUDGET_PAYMENTDTL", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}
    

    
}
