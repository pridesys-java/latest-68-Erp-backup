package com.pridesyserp.sl.service;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlBillcollection;
import com.pridesyserp.sl.jpa.entity.SlBillcollectionDtl;
import com.pridesyserp.sl.jpa.entity.SlDocFollowup;
import com.pridesyserp.sl.jpa.repo.SlBillcollectionDtlRepo;
import com.pridesyserp.sl.jpa.repo.SlBillcollectionRepo;
import com.pridesyserp.sl.jpa.repo.SlDocFollowupRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SL1090Service {
	private final ModelService modelService;
	private final CommonService commonService;
	private final SlBillcollectionRepo masterRepo;
	private final SlBillcollectionDtlRepo dtlRepo;

	@Transactional
	public AppResponse saveSlBillCollection(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, SlBillcollection.class);

		ObjectMapper objectMapper = new ObjectMapper();
		SlBillcollection master = objectMapper.convertValue(masterData, SlBillcollection.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlBillcollection.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlBillcollection.class, masterData);
			message = "Data Updated";
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlBillcollectionDtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

}
