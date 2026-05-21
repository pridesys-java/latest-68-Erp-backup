package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.HcProjection;
import com.pridesyserp.hc.jpa.entity.HcProjectiondtl;
import com.pridesyserp.hc.jpa.repo.HcProjectionRepo;
import com.pridesyserp.hc.jpa.repo.HcProjectiondtlRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1014Service {

	private final ModelService modelService;
	private final HcProjectionRepo masterRepo;
	private final HcProjectiondtlRepo dtlRepo;
	private final CommonService commonService;
	private final KeyDao keyDao;

	@Transactional
	public Map<String, Object> saveHcProjectionOrderEntry(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HcProjection.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HcProjection master = objectMapper.convertValue(masterData, HcProjection.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			String id = keyDao.getNewId("HC_PROJECTION", "PROJECTION_ID", String.valueOf(master.PROJECTION_DATE), null,
					null, null);
			master.PROJECTION_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HcProjection.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("PROJECTION_ID", master.PROJECTION_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HcProjection.class, masterData);
		}
		if (request.get("HC_PROJECTIONDTL") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("HC_PROJECTIONDTL"), HcProjectiondtl.class);

			request.put("HC_PROJECTIONDTL", srlDtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;

	}

}
