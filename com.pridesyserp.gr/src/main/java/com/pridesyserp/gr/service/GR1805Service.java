package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrPaymentAdvice;
import com.pridesyserp.gr.jpa.entity.GrPaymentAdvicedtl;
import com.pridesyserp.gr.jpa.entity.SlPaymentDiscount;
import com.pridesyserp.gr.jpa.repo.GrPaymentAdviceRepo;
import com.pridesyserp.gr.jpa.repo.GrPaymentAdvicedtlRepo;
import com.pridesyserp.gr.jpa.repo.GrSlPaymentDiscountRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1805Service {

	private final ModelService modelService;
	private final GrPaymentAdviceRepo masterRepo;
	private final GrPaymentAdvicedtlRepo dtlRepo;
	private final CommonService commonService;
	private final GrSlPaymentDiscountRepo paymentDiscountRepo;

	@Transactional
	public Map<String, Object> saveGrPaymentAdvice(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrPaymentAdvice.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrPaymentAdvice master = objectMapper.convertValue(masterData, GrPaymentAdvice.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrPaymentAdvice.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrPaymentAdvice.class, masterData);
		}

		if (request.get("SL_PAYMENT_ADVICEDTL") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_PAYMENT_ADVICEDTL"), GrPaymentAdvicedtl.class);

			request.put("SL_PAYMENT_ADVICEDTL", list);
		}
		
		if (request.get("SL_PAYMENT_DISCOUNT") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(paymentDiscountRepo, master,
					(List<Map<String, Object>>) request.get("SL_PAYMENT_DISCOUNT"), SlPaymentDiscount.class);

			request.put("SL_PAYMENT_DISCOUNT", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
