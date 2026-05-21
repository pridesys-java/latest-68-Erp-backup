package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.HcSampleTrack;
import com.pridesyserp.hc.jpa.entity.HcSampleTrackdtl;
import com.pridesyserp.hc.jpa.entity.HcSampletrackAction;
import com.pridesyserp.hc.jpa.repo.HcSampleTrackRepo;
import com.pridesyserp.hc.jpa.repo.HcSampleTrackdtlRepo;
import com.pridesyserp.hc.jpa.repo.HcSampletrackActionRepo;

import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1012Service {

	private final ModelService modelService;
	private final HcSampleTrackRepo masterRepo;
	private final HcSampleTrackdtlRepo dtlRepo;
	private final CommonService commonService;
	private final KeyDao keyDao;
	private final HcSampletrackActionRepo sampletrackActionRepo;

	@Transactional
	public Map<String, Object> saveHcSampleTrackingEntry(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HcSampleTrack.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HcSampleTrack master = objectMapper.convertValue(masterData, HcSampleTrack.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			String id = keyDao.getNewId("HC_SAMPLE_TRACK", "SAMPLE_TRACK_ID", String.valueOf(master.SAMPLE_TRACK_DATE),
					null, null, null);
			master.SAMPLE_TRACK_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HcSampleTrack.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("SAMPLE_TRACK_ID", master.SAMPLE_TRACK_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HcSampleTrack.class, masterData);
		}
		if (request.get("HC_SAMPLE_TRACKDTL") != null) {
			List<Map<String, Object>> srlDtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("HC_SAMPLE_TRACKDTL"), HcSampleTrackdtl.class);

			request.put("HC_SAMPLE_TRACKDTL", srlDtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;

	}

	public List<Map<String, Object>> saveHcSampleTrackActionList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(sampletrackActionRepo, data,
				HcSampletrackAction.class);
		return response;
	}

}
