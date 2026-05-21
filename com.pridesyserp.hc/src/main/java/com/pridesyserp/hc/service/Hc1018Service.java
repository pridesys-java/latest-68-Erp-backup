package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.HcInvoice;
import com.pridesyserp.hc.jpa.entity.HcInvoiceaddicol;
import com.pridesyserp.hc.jpa.entity.HcInvoiceaddicolhead;
import com.pridesyserp.hc.jpa.entity.HcInvoicediscount;
import com.pridesyserp.hc.jpa.entity.HcInvoicediscounthead;
import com.pridesyserp.hc.jpa.entity.HcInvoicedtl;
import com.pridesyserp.hc.jpa.repo.HcInvoiceRepo;
import com.pridesyserp.hc.jpa.repo.HcInvoiceaddicolRepo;
import com.pridesyserp.hc.jpa.repo.HcInvoiceaddicolheadRepo;
import com.pridesyserp.hc.jpa.repo.HcInvoicediscountRepo;
import com.pridesyserp.hc.jpa.repo.HcInvoicediscountheadRepo;
import com.pridesyserp.hc.jpa.repo.HcInvoicedtlRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1018Service {

	private final ModelService modelService;
	private final HcInvoiceRepo masterRepo;
	private final HcInvoicedtlRepo dtlRepo;
	private final HcInvoicediscountRepo discountRepo;
	private final HcInvoicediscountheadRepo discountheadRepo;
	private final CommonService commonService;
	private final KeyDao keyDao;
	private final HcInvoiceaddicolRepo invoiceaddicolRepo;
	private final HcInvoiceaddicolheadRepo invoiceaddicolheadRepo;

	@Transactional
	public Map<String, Object> saveHcInvoice(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HcInvoice.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HcInvoice master = objectMapper.convertValue(masterData, HcInvoice.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HcInvoice.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("INVOICE_ID", master.INVOICE_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HcInvoice.class, masterData);
		}
		if (request.get("HC_INVOICEDTL") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("HC_INVOICEDTL"), HcInvoicedtl.class);

			request.put("HC_INVOICEDTL", srlDtlList);
		}
		if (request.get("HC_INVOICEDISCOUNT") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(discountRepo, master,
					(List<Map<String, Object>>) request.get("HC_INVOICEDISCOUNT"), HcInvoicediscount.class);

			request.put("HC_INVOICEDISCOUNT", srlDtlList);
		}

		if (request.get("HC_INVOICEADDICOL") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(invoiceaddicolRepo, master,
					(List<Map<String, Object>>) request.get("HC_INVOICEADDICOL"), HcInvoiceaddicol.class);

			request.put("HC_INVOICEADDICOL", srlDtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;

	}

	public List<Map<String, Object>> saveHcInvoiceDiscountHead(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(discountheadRepo, data, HcInvoicediscounthead.class);
		return response;
	}

	public List<Map<String, Object>> saveHcInvoiceAddicolHead(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(invoiceaddicolheadRepo, data,
				HcInvoiceaddicolhead.class);
		return response;
	}

}
