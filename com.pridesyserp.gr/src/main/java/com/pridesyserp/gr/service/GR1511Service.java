package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import com.pridesyserp.gr.jpa.repo.GrBulletinRepo;
import com.pridesyserp.gr.jpa.repo.GrBulletindtlRepo;
import lombok.RequiredArgsConstructor;
import com.pridesyserp.gr.jpa.entity.GrBulletin;
import com.pridesyserp.gr.jpa.entity.GrBulletindtl;

@RequiredArgsConstructor
@Service
public class GR1511Service {

	private final ModelService modelService;
	private final GrBulletinRepo masterRepo;
	private final GrBulletindtlRepo dtlRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveGrBulletin(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrBulletin.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrBulletin master = objectMapper.convertValue(masterData, GrBulletin.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master.BULLETIN_ID = master.BULLETIN_NO.toString();

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrBulletin.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("BULLETIN_ID", master.BULLETIN_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrBulletin.class, masterData);
		}

		if (request.get("GR_BULLETINDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_BULLETINDTL"), GrBulletindtl.class);

			request.put("GR_BULLETINDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
