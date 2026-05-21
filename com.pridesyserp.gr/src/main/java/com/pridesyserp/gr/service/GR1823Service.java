/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1823Dao;
import com.pridesyserp.gr.jpa.entity.GrInvoice;
import com.pridesyserp.gr.jpa.entity.GrInvoiceaddicol;
import com.pridesyserp.gr.jpa.entity.GrInvoiceaddicolhead;
import com.pridesyserp.gr.jpa.entity.GrInvoicediscount;
import com.pridesyserp.gr.jpa.entity.GrInvoicediscounthead;
import com.pridesyserp.gr.jpa.entity.GrInvoicedtl;
import com.pridesyserp.gr.jpa.entity.GrInvoicesizedtl;
import com.pridesyserp.gr.jpa.repo.GrInvoiceRepo;
import com.pridesyserp.gr.jpa.repo.GrInvoiceaddicolRepo;
import com.pridesyserp.gr.jpa.repo.GrInvoiceaddicolheadRepo;
import com.pridesyserp.gr.jpa.repo.GrInvoicediscountRepo;
import com.pridesyserp.gr.jpa.repo.GrInvoicediscountheadRepo;
import com.pridesyserp.gr.jpa.repo.GrInvoicedtlRepo;
import com.pridesyserp.gr.jpa.repo.GrInvoicesizedtlRepo;

import lombok.RequiredArgsConstructor;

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
@RequiredArgsConstructor
public class GR1823Service {

	private final ModelService modelService;
	private final GrInvoiceRepo masterRepo;
	private final GrInvoicedtlRepo dtlRepo;
	private final GrInvoicediscountRepo grInvoicediscountRepo;
	private final GrInvoicesizedtlRepo grInvoicesizedtlRepo;
	private final GrInvoicediscountheadRepo grInvoicediscountheadRepo;
	private final GrInvoiceaddicolheadRepo grInvoiceaddicolheadRepo;
	private final GrInvoiceaddicolRepo grInvoiceaddicolRepo;
	private final GR1823Dao dao;
	private final CommonService commonService;

	@Transactional
	public GrInvoice saveInvoice(GrInvoice master) {

		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(masterRepo, master);
		if (master.DTL_LIST != null) {

			master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);

			for (GrInvoicedtl dtlSize : master.DTL_LIST) {
				if (dtlSize.DTL_LIST != null) {
					dtlSize.INVOICE_NO = master.pickNo();
					modelService.bindAccessInfoWithNoWhenInsert(dtlSize);
					if (dtlSize.SQL_STATE == Model.SQL_STATE_DELETE) {
						dtlRepo.deleteById(dtlSize.pickNo());
					} else {
						dtlSize = modelService.save(grInvoicesizedtlRepo, dtlSize);
					}

				}

			}

		}

		if (master.DTL_LIST_INVOICEDISCOUNT != null) {

			master.DTL_LIST_INVOICEDISCOUNT = modelService.saveDtls(grInvoicediscountRepo, master,
					master.DTL_LIST_INVOICEDISCOUNT);
		}

		if (master.DTL_LIST_INVOICEDISCOUNT_HEAD != null) {

			master.DTL_LIST_INVOICEDISCOUNT_HEAD = modelService.saveDtls(grInvoicediscountheadRepo, master,
					master.DTL_LIST_INVOICEDISCOUNT_HEAD);
		}

		return master;
	}

	@Transactional
	public Map savePostVoucher(GrInvoice master) {

		Map result = dao.savePostVoucher(master);
		return result;

	}

	@Transactional
	public GrInvoiceaddicolhead saveInvoiceHead(GrInvoiceaddicolhead master) {

		modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
		master = modelService.save(grInvoiceaddicolheadRepo, master);
		if (master.DTL_LIST != null) {

			master.DTL_LIST = modelService.saveDtls(grInvoiceaddicolRepo, master, master.DTL_LIST);

		}
		return master;
	}

	@Transactional
	public boolean delete(Long invoiceNo) {
		dtlRepo.delete(invoiceNo);
		grInvoicediscountRepo.delete(invoiceNo);
		masterRepo.deleteById(invoiceNo);
		return true;
		// INVOICE_NO
	}

	@Transactional
	public List<GrInvoicediscounthead> saveDiscountHead(List<GrInvoicediscounthead> masterList) {

		return modelService.saveDtls(grInvoicediscountheadRepo, masterList);
	}

	@Transactional
	public List<GrInvoiceaddicolhead> saveAddicoltHead(List<GrInvoiceaddicolhead> masterList) {

		return modelService.saveDtls(grInvoiceaddicolheadRepo, masterList);
	}

	@Transactional
	public List<GrInvoicesizedtl> saveSizeDtl(List<GrInvoicesizedtl> masterList) {

		return modelService.saveDtls(grInvoicesizedtlRepo, masterList);
	}

	@Transactional
	public Map getAitSalesInvValue(GrInvoice master) {

		Map result = dao.getAitSalesInvValue(master);
		return result;

	}

	@Transactional
	public boolean updateInviice(Long invoiceNo, Long postFlag) {

		if (postFlag == 1) {
			masterRepo.updateInvoiceChecked(invoiceNo);
		} else {
			masterRepo.updateInvoiceUnchecked(invoiceNo);
		}

		return true;
	}

	@Transactional
	public Map<String, Object> saveInvoiceMasterDtl(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrInvoice.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrInvoice master = objectMapper.convertValue(masterData, GrInvoice.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrInvoice.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrInvoice.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), GrInvoicedtl.class);

			request.put("DTL_LIST", list);
		}
		if (request.get("DTL_LIST_INVOICEDISCOUNT") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grInvoicediscountRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_INVOICEDISCOUNT"), GrInvoicediscount.class);

			request.put("DTL_LIST_INVOICEDISCOUNT", list);
		}
		if (request.get("GR_INVOICEADDICOL") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grInvoiceaddicolRepo, master,
					(List<Map<String, Object>>) request.get("GR_INVOICEADDICOL"), GrInvoiceaddicol.class);

			request.put("GR_INVOICEADDICOL", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public Map<String, Object> saveInvoiceDtl(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrInvoicedtl.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrInvoicedtl master = objectMapper.convertValue(masterData, GrInvoicedtl.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrInvoicedtl.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grInvoicesizedtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), GrInvoicesizedtl.class);

			request.put("DTL_LIST", list);
		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveInvoiceDiscountHead(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(grInvoicediscountheadRepo, data,
				GrInvoicediscounthead.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveInvoiceAddicol(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(grInvoiceaddicolheadRepo, data,
				GrInvoiceaddicolhead.class);
		return response;
	}
}
