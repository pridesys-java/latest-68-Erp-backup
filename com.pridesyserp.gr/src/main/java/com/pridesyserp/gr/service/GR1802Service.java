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
import com.pridesyserp.gr.dao.GR1802Dao;
import com.pridesyserp.gr.jpa.entity.GrBblc;
import com.pridesyserp.gr.jpa.entity.GrBblcaddicol;
import com.pridesyserp.gr.jpa.entity.GrBblcaddicolhead;
import com.pridesyserp.gr.jpa.entity.GrBblcdependency;
import com.pridesyserp.gr.jpa.entity.GrBblcpi;
import com.pridesyserp.gr.jpa.entity.GrBblcterms;
import com.pridesyserp.gr.jpa.entity.GrTermscondition;
import com.pridesyserp.gr.jpa.repo.GrBblcRepo;
import com.pridesyserp.gr.jpa.repo.GrBblcaddicolRepo;
import com.pridesyserp.gr.jpa.repo.GrBblcaddicolheadRepo;
import com.pridesyserp.gr.jpa.repo.GrBblcdependencyRepo;
import com.pridesyserp.gr.jpa.repo.GrBblcpiRepo;
import com.pridesyserp.gr.jpa.repo.GrBblctermsRepo;
import com.pridesyserp.gr.jpa.repo.GrTermsconditionRepo;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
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
public class GR1802Service {

	private final ModelService modelService;
	private final GrBblcRepo masterRepo;
	private final GrBblcdependencyRepo grBblcdependencyRepo;
	private final GrBblctermsRepo grBblctermsRepo;
	private final GrTermsconditionRepo grTermsconditionRepo;
	private final GrBblcaddicolRepo grBblcaddicolRepo;
	private final GrBblcaddicolheadRepo grBblcaddicolheadRepo;
	private final GrBblcpiRepo grBblcpiRepo;
	private final GR1802Dao dao;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveBblc(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrBblc.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrBblc master = objectMapper.convertValue(masterData, GrBblc.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrBblc.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrBblc.class, masterData);
		}

		if (request.get("DTL_LIST_BBLCADDICOL") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grBblcaddicolRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_BBLCADDICOL"), GrBblcaddicol.class);

			request.put("DTL_LIST_BBLCADDICOL", list);
		}
		if (request.get("DTL_LIST_BBLCDEPENDENCY") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grBblcdependencyRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_BBLCDEPENDENCY"), GrBblcdependency.class);

			request.put("DTL_LIST_BBLCDEPENDENCY", list);
		}
		if (request.get("DTL_LIST_BBLCPI") != null) {
			List<Map<String, Object>> list = saveDtlList(master,
					(List<Map<String, Object>>) request.get("DTL_LIST_BBLCPI"), GrBblcpi.class);

			request.put("DTL_LIST_BBLCPI", list);
		}
		if (request.get("DTL_LIST_BBLCTERMS") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(grBblctermsRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_BBLCTERMS"), GrBblcterms.class);

			request.put("DTL_LIST_BBLCTERMS", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	public <M extends Model, N extends Model> List<Map<String, Object>> saveDtlList(GrBblc master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrBblcpi dtl = objectMapper.convertValue(dtlData, GrBblcpi.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.BBLC_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				master = dao.processPromotionMass(master);
				if (master.PI_CHK > 0) {
					return responseList;
				}

				dtl = modelService.save(grBblcpiRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("BBLC_NO", dtl.BBLC_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grBblcpiRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveBblcaddicol(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(grBblcaddicolRepo, masterList, GrBblcaddicol.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveBblcdependency(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(grBblcdependencyRepo, masterList,
				GrBblcdependency.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveBblcpi(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(grBblcpiRepo, masterList, GrBblcpi.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveBblcterms(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(grBblctermsRepo, masterList, GrBblcterms.class);
		return response;
	}

	@Transactional
	public boolean delete(Long bblcNo) {
		grBblcaddicolRepo.delete(bblcNo);
		grBblcdependencyRepo.delete(bblcNo);
		grBblcpiRepo.delete(bblcNo);
		grBblctermsRepo.delete(bblcNo);
		masterRepo.deleteById(bblcNo);
		return true;
		// BBLC_NO
	}

	@Transactional
	public List<Map<String, Object>> saveTermscondition(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(grTermsconditionRepo, masterList,
				GrTermscondition.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveBblcaddicolhead(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(grBblcaddicolheadRepo, masterList,
				GrBblcaddicolhead.class);
		return response;
	}

	@Transactional
	public Map procCreateAmendement(GrBblc master) {

		Map result = dao.procCreateAmendement(master);
		return result;

	}

	@Transactional
	public Map procBblcDelete(GrBblc master) {

		Map result = dao.procBblcDelete(master);
		return result;

	}

	@Transactional
	public Map procPendingTaskList(GrBblc master) {

		Map result = dao.procPendingTaskList(master);
		return result;

	}

	@Transactional
	public Map procPassApprove(GrBblc master) {
		Map result = dao.procPassApprove(master);
		return result;

	}

	@Transactional
	public Map procApprove(GrBblc master) {

		Map result = dao.procApprove(master);
		return result;

	}

	@Transactional
	public Map procNotifyMarchent(Long bblcNo) {

		Map result = dao.procNotifyMarchent(bblcNo);
		return result;

	}
}
