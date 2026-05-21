package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.jpa.entity.*;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import com.pridesyserp.gr.jpa.repo.GrAppsetRepo;
import com.pridesyserp.gr.jpa.repo.GrAppsetdtlRepo;
import com.pridesyserp.gr.jpa.repo.GrAppuserRepo;

@Service
@RequiredArgsConstructor
public class GR1193Service {

	private final ModelService modelService;
	private final CommonService commonService;
	private final GrAppsetRepo masterRepo;
	private final GrAppsetdtlRepo dtlRepo;
	private final GrAppuserRepo appuserRepo;

	@Transactional
	public Map<String, Object> saveGrAppset(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrAppset.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrAppset master = objectMapper.convertValue(masterData, GrAppset.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrAppset.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrAppset.class, masterData);
		}

		if (request.get("GR_APPSETDTL") != null) {
			List<Map<String, Object>> list = saveDtlList(master,
					(List<Map<String, Object>>) request.get("GR_APPSETDTL"), GrAppsetdtl.class);

			request.put("GR_APPSETDTL", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	public <M extends Model, N extends Model> List<Map<String, Object>> saveDtlList(GrAppset master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrAppsetdtl dtl = objectMapper.convertValue(dtlData, GrAppsetdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.APPSET_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("APPSET_NO", dtl.APPSET_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}

			if (data.get("GR_APPUSER") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(appuserRepo, dtl,
						(List<Map<String, Object>>) data.get("GR_APPUSER"), GrAppuser.class);

				data.put("GR_APPUSER", list);
			}
			responseList.add(data);

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

}
