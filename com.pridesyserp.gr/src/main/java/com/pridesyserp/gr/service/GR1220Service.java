package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrOrderbudgettransfer;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgettransferdtl;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgettransfertrn;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgettransferRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgettransfertrnRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderbudgettransferdtlRepo;
//#IMPORT_SECTION#

@Service
public class GR1220Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrOrderbudgettransferRepo masterRepo;

	@Autowired
	GrOrderbudgettransfertrnRepo trnRepo;

	@Autowired
	GrOrderbudgettransferdtlRepo dtlRepo;

	@Autowired
	CommonService commonService;

	@Transactional
	public Map<String, Object> grOrderbudgettransferSingle(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrOrderbudgettransfer.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrOrderbudgettransfer master = objectMapper.convertValue(masterData, GrOrderbudgettransfer.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrOrderbudgettransfer.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrOrderbudgettransfer.class,
					masterData);
		}

		if (request.get("GR_ORDERBUDGETTRANSFERDTL") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_ORDERBUDGETTRANSFERDTL"),
					GrOrderbudgettransferdtl.class);

			request.put("GR_ORDERBUDGETTRANSFERDTL", list);
		}

		if (request.get("GR_ORDERBUDGETTRANSFERTRN") != null) {
			List<Map<String, Object>> list = modelService.saveDtl(trnRepo, master,
					(List<Map<String, Object>>) request.get("GR_ORDERBUDGETTRANSFERTRN"),
					GrOrderbudgettransfertrn.class);

			request.put("GR_ORDERBUDGETTRANSFERTRN", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
