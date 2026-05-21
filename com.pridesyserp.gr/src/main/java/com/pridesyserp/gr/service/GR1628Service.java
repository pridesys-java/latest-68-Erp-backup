package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.InItemsrl;
import com.pridesyserp.gr.jpa.entity.InLocation;
import com.pridesyserp.gr.jpa.entity.InTrn;
import com.pridesyserp.gr.jpa.entity.InTrndtl;
import com.pridesyserp.gr.jpa.repo.GrInLocationRepo;
import com.pridesyserp.gr.jpa.repo.GrInTrnRepo;
import com.pridesyserp.gr.jpa.repo.GrInTrndtlRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1628Service {

	private final ModelService modelService;
	private final GrInTrnRepo masterRepo;
	private final GrInTrndtlRepo dtlRepo;
	private final GrInLocationRepo locationRepo;
	private final CommonService commonService;
	private final KeyDao keyDao;

	@Transactional
	public Map<String, Object> saveGrAcceessoriesDirectIssue(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			String id = keyDao.getNewTrnId(master.TRNTYPE_NO, master.TRN_DATE);
			master.TRN_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveDtl(master, (List<Map<String, Object>>) request.get("DTL_LIST"),
					InTrndtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtl(InTrn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtl dtl = objectMapper.convertValue(dtlData, InTrndtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.TRN_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TRN_NO", dtl.TRN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);
			}

			if (data.get("DTL_LIST_LOCATION") != null) {
				List<Map<String, Object>> dtlLi = modelService.saveDtl(locationRepo, master,
						(List<Map<String, Object>>) data.get("DTL_LIST_LOCATION"), InLocation.class);

				data.put("DTL_LIST_LOCATION", dtlLi);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

}
