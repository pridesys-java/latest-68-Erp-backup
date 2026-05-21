package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.dao.Hc1008Dao;
import com.pridesyserp.hc.jpa.entity.HcStickerDtl;
import com.pridesyserp.hc.jpa.entity.HcStickerMst;
import com.pridesyserp.hc.jpa.repo.HcStickerDtlRepo;
import com.pridesyserp.hc.jpa.repo.HcStickerMstRepo;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1008Service {

	private final ModelService modelService;
	private final HcStickerMstRepo masterRepo;
	private final HcStickerDtlRepo dtlRepo;
	private final CommonService commonService;
	private final Hc1008Dao dao;
	private final KeyDao keyDao;

	@Transactional
	public Map<String, Object> saveHcStickerMstAndDtl(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HcStickerMst.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HcStickerMst master = objectMapper.convertValue(masterData, HcStickerMst.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			String id = keyDao.getNewId("HC_STICKER_MST", "STICKER_MST_ID", null, null, null, null);
			master.STICKER_MST_ID = id;
			LocalDateTime now = LocalDateTime.now();
			master.BARCODE_CREATE_DATE = now;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HcStickerMst.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("STICKER_MST_ID", id);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HcStickerMst.class, masterData);
		}

		if (request.get("HC_STICKER_DTL") != null) {
			List<Map<String, Object>> dtlList = saveStickerDtl(master,
					(List<Map<String, Object>>) request.get("HC_STICKER_DTL"), HcStickerDtl.class);

			request.put("HC_STICKER_DTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveStickerDtl(HcStickerMst master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			HcStickerDtl dtl = objectMapper.convertValue(dtlData, HcStickerDtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.STICKER_MST_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dao.hc1008StickerDtlPreInsert(data);

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("STICKER_MST_NO", dtl.STICKER_MST_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

}
