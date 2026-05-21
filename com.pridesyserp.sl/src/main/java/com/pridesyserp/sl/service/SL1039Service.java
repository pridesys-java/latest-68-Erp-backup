/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlDoctype;
import com.pridesyserp.sl.jpa.entity.SlIndContract;
import com.pridesyserp.sl.jpa.entity.SlIndIndent;
import com.pridesyserp.sl.jpa.entity.SlIndIndentdtl;
import com.pridesyserp.sl.jpa.entity.SlIndInvoice;
import com.pridesyserp.sl.jpa.entity.SlIndInvoicedtl;
import com.pridesyserp.sl.jpa.entity.SlIndOthercondition;
import com.pridesyserp.sl.jpa.entity.SlIndRequisition;
import com.pridesyserp.sl.jpa.entity.SlIndSuppoffer;
import com.pridesyserp.sl.jpa.repo.SlDoctypeRepo;
import com.pridesyserp.sl.jpa.repo.SlIndContractRepo;
import com.pridesyserp.sl.jpa.repo.SlIndContractdtlRepo;
import com.pridesyserp.sl.jpa.repo.SlIndIndentRepo;
import com.pridesyserp.sl.jpa.repo.SlIndIndentdtlRepo;
import com.pridesyserp.sl.jpa.repo.SlIndInvoiceRepo;
import com.pridesyserp.sl.jpa.repo.SlIndInvoicedtlRepo;
import com.pridesyserp.sl.jpa.repo.SlIndOtherconditionRepo;
import com.pridesyserp.sl.jpa.repo.SlIndRequisitionRepo;
import com.pridesyserp.sl.jpa.repo.SlIndRequisitiondtlRepo;
import com.pridesyserp.sl.jpa.repo.SlIndSuppofferRepo;
import com.pridesyserp.sl.jpa.repo.SlIndSuppofferdtlRepo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */

@Service
public class SL1039Service {

	@Autowired
	ModelService modelService;

	@Autowired
	AuthService auth;

	@Autowired
	SpRepo spRepo;

	@Autowired
	SlIndInvoiceRepo masterRepo;

	@Autowired
	SlIndInvoicedtlRepo indInvoicedtlRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveSlIndInvoice(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlIndInvoice.class);
		if (request.get("SL_IND_INVOICEDTL") != null) {
			masterData.put("SL_IND_INVOICEDTL",
					modelService.getDtlList(request, "SL_IND_INVOICEDTL", SlIndInvoicedtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlIndInvoice master = objectMapper.convertValue(masterData, SlIndInvoice.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

			Map<String, Object> param = new HashMap<>();
			param.put("P_DOC_DATE", master.DOC_DATE);
			param.put("P_DOC_ID", master.DOC_ID);
			param.put("P_CUSTOMER_NO", request.get("CUSTOMER_NO"));
			param.put("G_COMPANY_NO", auth.getCompanyNo());
			param.put("G_USER_NO", auth.getUserNo());

			String id = spRepo.callFunctionString("FG_SL1039_DOC_ID_GEN", param);
			master.DOC_ID = id;

			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlIndInvoice.class), master.pickNo());
			request.put("DOC_ID", master.DOC_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlIndInvoice.class, masterData);
		}

		if (master.SL_IND_INVOICEDTL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(indInvoicedtlRepo, master,
					(List<Map<String, Object>>) request.get("SL_IND_INVOICEDTL"), SlIndInvoicedtl.class);

			request.put("SL_IND_INVOICEDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;
	}

}
