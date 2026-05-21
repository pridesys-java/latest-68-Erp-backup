/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1014Dao;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.jpa.entity.SlCustomer;
import com.pridesyserp.sl.jpa.entity.SlInvoice;
import com.pridesyserp.sl.jpa.entity.SlInvoiceContract;
import com.pridesyserp.sl.jpa.entity.SlInvoicedtl;
import com.pridesyserp.sl.jpa.entity.SlSiterm;
import com.pridesyserp.sl.jpa.entity.SlTermsetup;
import com.pridesyserp.sl.jpa.repo.SlCollectionRepo;
import com.pridesyserp.sl.jpa.repo.SlInvoiceContractRepo;
import com.pridesyserp.sl.jpa.repo.SlInvoiceRepo;
import com.pridesyserp.sl.jpa.repo.SlInvoicedtlRepo;
import com.pridesyserp.sl.jpa.repo.SlSitermRepo;
import com.pridesyserp.sl.jpa.repo.SlTermsetupRepo;

import oracle.sql.DATE;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import java.util.Map;

import javax.persistence.Id;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

/**
 *
 * SL_1014 Sales Invoice
 */
@Service
public class SL1014Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	SlInvoiceRepo masterRepo;
	@Autowired
	SlInvoicedtlRepo dtlRepo;
	@Autowired
	SlCollectionRepo dtlCollectionRepo;
	@Autowired
	SlInvoiceContractRepo slInvoiceContractRepo;
	@Autowired
	SlTermsetupRepo termsetupRepo;

	@Autowired
	SlSitermRepo sitermRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	SL1014Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveInvoice(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlInvoice.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlInvoice master = objectMapper.convertValue(masterData, SlInvoice.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.SI_NO = keyDao.getPk("BM_SI_NO", "SI_NO", null);

			Map result = dao.invoicePreInsert(master);

			if (master.SI_ID == null && result.get("P_OUT_SI_ID") != null) {
				master.SI_ID = result.get("P_OUT_SI_ID").toString();
			}
			if (result.get("P_OUT_BU_NO") != null) {
				master.BU_NO = Long.parseLong(result.get("P_OUT_BU_NO").toString());
				request.put("BU_NO", master.BU_NO);
			}
			if (result.get("P_OUT_SALES_TYPE") != null) {
				master.SALES_TYPE = result.get("P_OUT_SALES_TYPE").toString();
				request.put("SALES_TYPE", master.SALES_TYPE);
			}
			if (result.get("P_OUT_SALES_TYPE_NO") != null) {
				master.SALES_TYPE_NO = Long.parseLong(result.get("P_OUT_SALES_TYPE_NO").toString());
				request.put("SALES_TYPE_NO", master.SALES_TYPE_NO);
			}
			if (result.get("P_OUT_MATURITY_DATE") != null) {
				java.sql.Timestamp ts = (java.sql.Timestamp) result.get("P_OUT_MATURITY_DATE");
				java.sql.Date maturityDate = new java.sql.Date(ts.getTime());
				master.MATURITY_DATE = maturityDate;
				request.put("MATURITY_DATE", master.MATURITY_DATE);
			}
			if (result.get("P_OUT_STATUS_NO") != null) {
				master.STATUS_NO = Long.parseLong(result.get("P_OUT_STATUS_NO").toString());
				request.put("STATUS_NO", master.STATUS_NO);
			}

			modelService.bindAccessInfo(master);
			master = modelService.save(masterRepo, master);
			dao.invoicePostInsert(master);

			request.put("SI_NO", master.SI_NO);
			request.put("SI_ID", master.SI_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			dao.invoicePreUpdate(master);

			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlInvoice.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveSlInvoiceDtlList(master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlInvoicedtl.class);

			request.put("DTL_LIST", dtlList);

		}

		if (request.get("SL_SITERM") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(sitermRepo, master,
					(List<Map<String, Object>>) request.get("SL_SITERM"), SlSiterm.class);

			request.put("SL_SITERM", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			dao.invoicePreDelete(master);
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSlInvoiceDtlList(SlInvoice master,
			List<Map<String, Object>> dtlList, Class<SlInvoicedtl> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SlInvoicedtl dtl = objectMapper.convertValue(dtlData, entityClass);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.SI_DTL_NO = keyDao.getPk("BM_SI_DTL_NO", "SI_DTL_NO", null);
				dtl.SI_NO = master.pickNo();

				Map result = dao.invoicedtlPreInsert(master, dtl);

				if (result.get("P_OUT_UNIT_CONVERSION") != null) {
					dtl.UNIT_CONVERSION = Long.parseLong(result.get("P_OUT_UNIT_CONVERSION").toString());
					data.put("UNIT_CONVERSION", dtl.UNIT_CONVERSION);
				}
				if (result.get("P_OUT_PACK_QTY") != null) {
					dtl.PACK_QTY = Long.parseLong(result.get("P_OUT_PACK_QTY").toString());
					data.put("PACK_QTY", dtl.PACK_QTY);
				}

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(SlInvoicedtl.class), dtl.pickNo());
				data.put("SI_DTL_NO", dtl.SI_DTL_NO);
				data.put("SI_NO", dtl.SI_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dao.invoicedtlPreUpdate(master, dtl);
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				if (master.AC_VOUCHER_NO == null) {
					dao.glChkVoucher(master);
					if (master.VOUCHER_CHK != "D") {
						dao.invoicedtlPreDelete(master, dtl);
						dtlRepo.deleteById(dtl.pickNo());
					} else {
						dtl.DELET_MSG = "'Account  posting done!! Delete Not Allowed'";
					}
				} else {
					dtl.DELET_MSG = "'AC_VOUCHER_NO created!! Delete Not Allowed'";
				}
			}
		}

		return responseList;
	}

	@Transactional
	public boolean delete(Long slNo) {
		dtlRepo.delete(slNo);
		dtlCollectionRepo.delete(slNo);
		masterRepo.deleteById(slNo);
		return true;
		// SI_NO
	}
//03

	@Transactional
	public Map deleteVoucher(SlInvoice data) {
		Map result = dao.deleteVoucher(data);
		return result;

	}
//04

	@Transactional
	public Map saveGlPost(SlInvoice slInvoice) {

		Map result = dao.saveGlPost(slInvoice);
		return result;

	}

	@Transactional
	public Map savePost(SlInvoice slInvoice) {

		Map result = dao.savePost(slInvoice);
		result.put("SI_NO", slInvoice.SI_NO);

		return result;

	}

	@Transactional
	public SlInvoice saveChange(SlInvoice slInvoice) {

		if (slInvoice.Approve == 1L) {
			slInvoice.APPROVE_BY = auth.getUserNo();

			masterRepo.updateSlInvoice(slInvoice.APPROVE_BY, slInvoice.APPROVE_DATE, slInvoice.SI_NO);
			slInvoice.STATUS = "Approved";
		} else {
			slInvoice.APPROVE_BY = null;
			slInvoice.APPROVE_DATE = null;

			masterRepo.update(slInvoice.SI_NO);
			slInvoice.STATUS = "Waiting";

		}

		return slInvoice;

	}

	@Transactional
	public List<Map<String, Object>> saveSlCollection(List<Map<String, Object>> request) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : request) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, SlCollection.class);
			SlCollection dtl = objectMapper.convertValue(dtlData, SlCollection.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				Map result = dao.slCollectionPreInsert(data);

				if (result.get("P_OUT_SC_ID") != null) {
					dtl.SC_ID = result.get("P_OUT_SC_ID").toString();
					data.put("SC_ID", dtl.SC_ID);
				}
				if (result.get("P_OUT_DOC_REC_NO") != null) {
					dtl.DOC_REC_NO = result.get("P_OUT_DOC_REC_NO").toString();
					data.put("DOC_REC_NO", dtl.DOC_REC_NO);
				}
				if (result.get("P_OUT_COST_NO") != null) {
					dtl.COST_NO = Long.parseLong(result.get("P_OUT_COST_NO").toString());
					data.put("COST_NO", dtl.COST_NO);
				}

				dtl = modelService.save(dtlCollectionRepo, dtl);
				dao.slCollectionPostInsert(data);

				data.put(commonService.getPkName(SlCollection.class), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {

				Map result = dao.slCollectionPreUpdate(data);

				if (result.get("P_OUT_DOC_REC_NO") != null) {
					dtlData.put("DOC_REC_NO", result.get("DOC_REC_NO"));
					data.put("DOC_REC_NO", result.get("DOC_REC_NO"));
				}

				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), SlCollection.class, dtlData);
				dao.slCollectionPostUpdate(data);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.slCollectionPreDelete(data);
				dtlCollectionRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveInvoiceContact(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(slInvoiceContractRepo, request,
				SlInvoiceContract.class);
		return response;
	}

	public List<Map<String, Object>> saveSlTermSetup(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(termsetupRepo, dataList, SlTermsetup.class);
		return response;
	}

	public List<Map<String, Object>> saveSlSiTermSetup(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(sitermRepo, dataList, SlSiterm.class);
		return response;
	}

}
