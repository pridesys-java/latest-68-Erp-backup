package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 17 September 2025
 */

@Service
public class IN1159Service {

	@Autowired
	ModelService modelService;

	@Autowired
	InTrnRepo masterRepo;

	@Autowired
	InTrndtlRepo dtlRepo;

	@Autowired
	InLocationRepo dtlLocationRepo;

	@Autowired
	InItemsrlRepo dtlItemsrlRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveReconeYarnReceiveProduction(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {

			List<Map<String, Object>> dtlList = saveDtls(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InTrndtl.class);

			request.put("DTL_LIST", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InTrn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
				dtlTrn.TRN_NO = master.TRN_NO;
				dtlTrn = modelService.save(dtlRepo, dtlTrn);

				data.put(commonService.getPkName(entityClass), dtlTrn.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
				data.put("message", dtlTrn.TRND_NO + " inserted successfully!");
			} else if (dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), entityClass, dtlData);

				data.put("message", dtlTrn.TRND_NO + " updated successfully!");
			}

			if (data.get("DTL_LIST_LOCATION") != null) {
				List<Map<String, Object>> locDtlList = modelService.saveDtl(dtlLocationRepo, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", locDtlList);
			}

			if (data.get("DTL_LIST_ITEM_SRL") != null) {
				List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlItemsrlRepo, dtlTrn,
						(List<Map<String, Object>>) data.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

				data.put("DTL_LIST_ITEM_SRL", srlDtlList);
			}
			responseList.add(data);

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLocationRepo.delete(dtlTrn.TRND_NO);
				dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
				dtlRepo.deleteById(dtlTrn.TRND_NO);
				data.put("message", dtlTrn.TRND_NO + " deleted successfully!");
			}
		}

		return responseList;
	}

}
