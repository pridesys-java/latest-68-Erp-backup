/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1073Dao;
import com.pridesyserp.sl.jpa.entity.SlAdjInvoice;
import com.pridesyserp.sl.jpa.entity.SlPi;
import com.pridesyserp.sl.jpa.entity.SlPidtl;
import com.pridesyserp.sl.jpa.entity.SlPidtlIteminfo;
import com.pridesyserp.sl.jpa.entity.SlPiterm;
import com.pridesyserp.sl.jpa.entity.SlTermsetup;
import com.pridesyserp.sl.jpa.repo.SlAdjInvoiceRepo;
import com.pridesyserp.sl.jpa.repo.SlPiRepo;
import com.pridesyserp.sl.jpa.repo.SlPidtlIteminfoRepo;
import com.pridesyserp.sl.jpa.repo.SlPidtlRepo;
import com.pridesyserp.sl.jpa.repo.SlPitermRepo;
import com.pridesyserp.sl.jpa.repo.SlTermsetupRepo;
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
public class SL1073Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	SlPiRepo masterRepo;
	@Autowired
	SlPidtlRepo dtlRepo;

	@Autowired
	SlPitermRepo piTermRepo;

	@Autowired
	SlPidtlIteminfoRepo pidtlIteminfoRepo;

	@Autowired
	SlTermsetupRepo termsStupRepo;

	@Autowired
	SlAdjInvoiceRepo adjInvoiceRepo;

	@Autowired
	SL1073Dao dao;

	@Autowired
	private KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveProformaInvoice(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlPi.class);
		if (request.get("DTL_LIST_TERM") != null) {
			masterData.put("DTL_LIST_TERM", modelService.getDtlList(request, "DTL_LIST_TERM", SlPiterm.class));
		}
		if (request.get("DTL_LIST_ITEM_INFO") != null) {
			masterData.put("DTL_LIST_ITEM_INFO",
					modelService.getDtlList(request, "DTL_LIST_ITEM_INFO", SlPidtlIteminfo.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlPi master = objectMapper.convertValue(masterData, SlPi.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.PI_ID = keyDao.getId(master.pickTableName(), "PI_ID", null, master.PI_DATE, master.CUSTOMER_ID,
					master.PI_PAYMENT.toString());
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlPi.class), master.pickNo());
			request.put("PI_ID", master.PI_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlPi.class, masterData);
		}

		if (master.DTL_LIST_TERM != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(piTermRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_TERM"), SlPiterm.class);

			request.put("DTL_LIST_TERM", dtlList);
		}

		if (master.DTL_LIST_ITEM_INFO != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(pidtlIteminfoRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_ITEM_INFO"), SlPidtlIteminfo.class);

			request.put("DTL_LIST_ITEM_INFO", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;
	}

	@Transactional

	public List<Map<String, Object>> saveTermSetup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(termsStupRepo, request, SlTermsetup.class);
		return response;

	}

	@Transactional

	public List<SlPiterm> saveTerm(List<SlPiterm> master) {

		return modelService.saveDtls(piTermRepo, master);

	}

	@Transactional
	public Map<String, Object> saveProformaInvoiceDtl(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlPidtl.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlAdjInvoice.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlPidtl master = objectMapper.convertValue(masterData, SlPidtl.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlPidtl.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlPidtl.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(adjInvoiceRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlAdjInvoice.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;
	}

	@Transactional
	public boolean delete(Long piNo) {
		adjInvoiceRepo.delete(piNo);
		dtlRepo.delete(piNo);
		piTermRepo.delete(piNo);
		pidtlIteminfoRepo.delete(piNo);
		masterRepo.deleteById(piNo);
		return true;
		// PI_NO
	}

	@Transactional
	public boolean deleteDtl(Long piDtlNo) {
		adjInvoiceRepo.deleteDtl(piDtlNo);
		dtlRepo.deleteById(piDtlNo);
		return true;
		// PIDTL_NO
	}

	@Transactional
	public Map saveApproveFlag(SlPi master) {

		Map result = dao.saveApproveFlag(master);
		return result;

	}

	@Transactional
	public Map procCreateLc(SlPi master) {

		Map result = dao.procCreateLc(master);
		return result;

	}

}
