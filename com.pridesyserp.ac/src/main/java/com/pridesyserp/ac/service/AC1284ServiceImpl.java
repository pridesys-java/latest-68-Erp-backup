package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.jpa.entity.InPurcontractLoan;
import com.pridesyserp.ac.jpa.entity.SlNegotiation;
import com.pridesyserp.ac.jpa.entity.SlPayAdvicedtl;
import com.pridesyserp.ac.jpa.entity.SlPaymentDiscount;
import com.pridesyserp.ac.jpa.entity.SlRealization;
import com.pridesyserp.ac.jpa.repo.InPurcontractLoanRepo;
import com.pridesyserp.ac.jpa.repo.AcNegotiationRepo;
import com.pridesyserp.ac.jpa.repo.AcPayAdvicedtlRepo;
import com.pridesyserp.ac.jpa.repo.AcPaymentDiscountRepo;
import com.pridesyserp.ac.jpa.repo.AcRealizationRepo;
import com.pridesyserp.ac.jpa.repo.AcSlBillcollectionDistRepo;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
public class AC1284ServiceImpl implements AC1284Service {

	@Autowired
	SpRepo spRepo;

	@Autowired
	AuthService authService;

	@Autowired
	ModelService modelService;

	@Autowired
	AcNegotiationRepo masterRepo;

	@Autowired
	AcPaymentDiscountRepo paymentDiscountRepo;

	@Autowired
	AcPayAdvicedtlRepo payAdvicedtlRepo;

	@Autowired
	AcRealizationRepo realizationRepo;

	@Autowired
	private CommonService commonService;

	@Override
	@Transactional
	public Map<String, Object> saveExportRealizationGmtInvoice(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlNegotiation.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlNegotiation master = objectMapper.convertValue(masterData, SlNegotiation.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> params = new HashMap<>();
			params.put("P_TABLE", "SL_NEGOTIATION");
			params.put("P_COLUMNN", "NEGOTIATION_ID");
			params.put("P_DATE", master.NEGOTIATION_DATE);
			params.put("P_PARENT_NO", null);
			params.put("P_PARENT_COLUMN", null);
			params.put("G_COMPANY_NO", authService.getCompanyNo());
			params.put("G_USER_NO", authService.getUserNo());

			String reqId = spRepo.callFunctionString(null, "FG_ID_GENERATE_JAVA", params);
			master.NEGOTIATION_ID = reqId;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlNegotiation.class), master.pickNo());
			request.put("NEGOTIATION_ID", master.NEGOTIATION_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			java.util.Date now = new java.util.Date();
			SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
			String formattedDate = formatter.format(now);

			master.SS_MODIFIER = authService.getUserNo();
			master.SS_MODIFIED_ON = formattedDate.toString();

			masterData.put("SS_MODIFIER", master.SS_MODIFIER);
			masterData.put("SS_MODIFIED_ON", master.SS_MODIFIED_ON);

			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlNegotiation.class, masterData);

			request.put("SS_MODIFIER", master.SS_MODIFIER);
			request.put("SS_MODIFIED_ON", master.SS_MODIFIED_ON);

		}

		if (request.get("SL_PAYMENT_DISCOUNT_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(paymentDiscountRepo, master,
					(List<Map<String, Object>>) request.get("SL_PAYMENT_DISCOUNT_LIST"), SlPaymentDiscount.class);

			request.put("SL_PAYMENT_DISCOUNT_LIST", dtlList);
		}

		if (request.get("SL_PAY_ADVICEDTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(payAdvicedtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_PAY_ADVICEDTL_LIST"), SlPayAdvicedtl.class);

			request.put("SL_PAY_ADVICEDTL_LIST", dtlList);
		}

		if (request.get("SL_REALIZATION_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(realizationRepo, master,
					(List<Map<String, Object>>) request.get("SL_PAYMENT_DISCOUNT_LIST"), SlRealization.class);

			request.put("SL_REALIZATION_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
