package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrItemreturn;
import com.pridesyserp.gr.jpa.entity.GrItemreturndtl;
import com.pridesyserp.gr.jpa.entity.GrItemreturnsrl;
import com.pridesyserp.gr.jpa.entity.GrObjectNotes;
import com.pridesyserp.gr.jpa.repo.GrItemreturnRepo;
import com.pridesyserp.gr.jpa.repo.GrItemreturndtlRepo;
import com.pridesyserp.gr.jpa.repo.GrItemreturnsrlRepo;
import com.pridesyserp.gr.jpa.repo.GrObjectNotesRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1657Service {

	private final ModelService modelService;
	private final GrItemreturnRepo masterRepo;
	private final GrItemreturndtlRepo dtlRepo;
	private final GrItemreturnsrlRepo srlRepo;
	private final CommonService commonService;
	private final KeyDao keyDao;

	@Transactional
	public Map<String, Object> saveFabricReturnBackToStore(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrItemreturn.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrItemreturn master = objectMapper.convertValue(masterData, GrItemreturn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			String id = keyDao.getNewId("GR_ITEMRETURN", "ITEMRETURN_ID", String.valueOf(master.RETURN_DATE), null,
					null, null);
			master.ITEMRETURN_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrItemreturn.class), master.pickNo());
			request.put("ITEMRETURN_ID", master.ITEMRETURN_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrItemreturn.class, masterData);
		}

		if (request.get("GR_ITEMRETURNDTL") != null) {
			List<Map<String, Object>> dtlList = saveItemReturnDtl(master,
					(List<Map<String, Object>>) request.get("GR_ITEMRETURNDTL"), GrItemreturndtl.class);

			request.put("GR_ITEMRETURNDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveItemReturnDtl(GrItemreturn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrItemreturndtl dtl = objectMapper.convertValue(dtlData, GrItemreturndtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.ITEMRETURN_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("STICKER_MST_NO", dtl.ITEMRETURN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);
			}

			if (data.get("GR_ITEMRETURNSRL") != null) {
				List<Map<String, Object>> srlList = modelService.saveDtl(srlRepo, master,
						(List<Map<String, Object>>) data.get("GR_ITEMRETURNSRL"), GrItemreturnsrl.class);

				data.put("GR_ITEMRETURNSRL", srlList);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

}
