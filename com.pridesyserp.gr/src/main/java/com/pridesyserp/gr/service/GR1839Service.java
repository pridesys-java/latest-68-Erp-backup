package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.dao.GR1839Dao;
import com.pridesyserp.gr.jpa.entity.GrPi;
import com.pridesyserp.gr.jpa.entity.GrPiHsCode;
import com.pridesyserp.gr.jpa.entity.GrPidtl;
import com.pridesyserp.gr.jpa.entity.GrPipaymentcharge;
import com.pridesyserp.gr.jpa.repo.GrPiHsCodeRepo;
import com.pridesyserp.gr.jpa.repo.GrPiRepo;
import com.pridesyserp.gr.jpa.repo.GrPidtlRepo;
import com.pridesyserp.gr.jpa.repo.GrPipaymentchargeRepo;
import lombok.RequiredArgsConstructor;

/**
 * @author Md. Meher Dewan on 8th April 2026
 */

@Service
@RequiredArgsConstructor
public class GR1839Service {

	private final ModelService modelService;
	private final GrPiRepo masterRepo;
	private final CommonService commonService;
	private final GR1839Dao dao;
	private final GrPidtlRepo grPidtlRepo;
	private final GrPipaymentchargeRepo grPipaymentchargeRepo;
	private final GrPiHsCodeRepo piHsCodeRepo;

	@Transactional
	public Map<String, Object> saveGrInternalPiEntry(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrPi.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrPi master = objectMapper.convertValue(masterData, GrPi.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			String entryNo = dao.getEntryNo(master);
			master.ENTRY_NO = entryNo;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrPi.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrPi.class, masterData);
		}

		if (request.get("GR_PIDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grPidtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_PIDTL"), GrPidtl.class);

			request.put("GR_PIDTL", dtlList);
		}
		if (request.get("GR_PIPAYMENTCHARGE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grPipaymentchargeRepo, master,
					(List<Map<String, Object>>) request.get("GR_PIPAYMENTCHARGE"), GrPipaymentcharge.class);

			request.put("GR_PIPAYMENTCHARGE", dtlList);
		}

		if (request.get("GR_PI_HS_CODE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(piHsCodeRepo, master,
					(List<Map<String, Object>>) request.get("GR_PI_HS_CODE"), GrPiHsCode.class);

			request.put("GR_PI_HS_CODE", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}
}
