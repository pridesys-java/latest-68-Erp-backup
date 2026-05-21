package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.AcBankdtl;
import com.pridesyserp.sl.jpa.entity.InItemCompPolSetup;
import com.pridesyserp.sl.jpa.entity.InItemCompPolTrancSetup;
import com.pridesyserp.sl.jpa.entity.InItemGroupCompPolSetup;
import com.pridesyserp.sl.jpa.entity.SlConfig;
import com.pridesyserp.sl.jpa.entity.SlHrBu;
import com.pridesyserp.sl.jpa.entity.SlItemOrganicSetup;
import com.pridesyserp.sl.jpa.entity.SlSalesType;
import com.pridesyserp.sl.jpa.entity.SlSalestypeSalesAcc;
import com.pridesyserp.sl.jpa.repo.AcBankdtlRepo;
import com.pridesyserp.sl.jpa.repo.InItemCompPolSetupRepo;
import com.pridesyserp.sl.jpa.repo.InItemCompPolTrancSetupRepo;
import com.pridesyserp.sl.jpa.repo.InItemGroupCompPolSetupRepo;
import com.pridesyserp.sl.jpa.repo.SlConfigRepo;
import com.pridesyserp.sl.jpa.repo.SlHrBuRepo;
import com.pridesyserp.sl.jpa.repo.SlItemOrganicSetupRepo;
import com.pridesyserp.sl.jpa.repo.SlSalesTypeRepo;
import com.pridesyserp.sl.jpa.repo.SlSalestypeSalesAccRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan on 17th Feb 2025
 */

@Service
@RequiredArgsConstructor
public class SL1107Service {

	private final ModelService modelService;
	private final AcBankdtlRepo acBankdtlRepo;
	private final SlConfigRepo slConfigRepo;
	private final SlHrBuRepo slHrBuRepo;
	private final SlSalestypeSalesAccRepo salestypeSalesAccRepo;
	private final SlSalesTypeRepo slSalesTypeRepo;
	private final InItemCompPolSetupRepo inItemCompPolSetupRepo;
	private final InItemGroupCompPolSetupRepo inItemGroupCompPolSetupRepo;
	private final InItemCompPolTrancSetupRepo inItemCompPolTrancSetupRepo;
	private final SlItemOrganicSetupRepo slItemOrganicSetupRepo;
	private final CommonService commonService;

	public List<Map<String, Object>> saveAcBankDtl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(acBankdtlRepo, request, AcBankdtl.class);
		return response;
	}

	public Map<String, Object> saveSlConfigSingle(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, SlConfig.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlConfig master = objectMapper.convertValue(masterData, SlConfig.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlConfig.class, masterData);
		}

		return request;

	}

	public List<Map<String, Object>> saveHrBuMasterList(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(slHrBuRepo, request, SlHrBu.class);
		return response;
	}

	public List<Map<String, Object>> saveSalestypeSalesAcc(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(salestypeSalesAccRepo, request,
				SlSalestypeSalesAcc.class);
		return response;
	}

	public List<Map<String, Object>> saveSlSalestype(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(slSalesTypeRepo, request, SlSalesType.class);
		return response;
	}

	public Map<String, Object> saveInItemCompPolSetup(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, InItemCompPolSetup.class);
		if (request.get("IN_ITEM_GROUP_COMP_POL_SETUP") != null) {
			masterData.put("IN_ITEM_GROUP_COMP_POL_SETUP",
					modelService.getDtlList(request, "IN_ITEM_GROUP_COMP_POL_SETUP", InItemGroupCompPolSetup.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InItemCompPolSetup master = objectMapper.convertValue(masterData, InItemCompPolSetup.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(inItemCompPolSetupRepo, master);

			request.put(commonService.getPkName(InItemCompPolSetup.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItemCompPolSetup.class, masterData);
		}

		if (master.IN_ITEM_GROUP_COMP_POL_SETUP != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(inItemGroupCompPolSetupRepo, master,
					(List<Map<String, Object>>) request.get("IN_ITEM_GROUP_COMP_POL_SETUP"),
					InItemGroupCompPolSetup.class);

			request.put("IN_ITEM_GROUP_COMP_POL_SETUP", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			inItemCompPolSetupRepo.delete(master);
		}

		return request;
	}

	public List<Map<String, Object>> saveInItemCompPolTranSetup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(inItemCompPolTrancSetupRepo, request,
				InItemCompPolTrancSetup.class);
		return response;
	}

	public List<Map<String, Object>> saveSlItemOrganicSetup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(slItemOrganicSetupRepo, request,
				SlItemOrganicSetup.class);
		return response;
	}

}
