package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrCommPo;
import com.pridesyserp.gr.jpa.repo.GrCommPoRepo;
import com.pridesyserp.gr.jpa.entity.GrCommPodtl;
import com.pridesyserp.gr.jpa.repo.GrCommPodtlRepo;
import com.pridesyserp.gr.jpa.repo.GrCommPosizedtlRepo;

import lombok.RequiredArgsConstructor;

import com.pridesyserp.gr.jpa.entity.GrCommPo;
import com.pridesyserp.gr.jpa.repo.GrCommPoRepo;
import com.pridesyserp.gr.jpa.entity.GrCommPosizedtl;
import com.pridesyserp.gr.jpa.repo.GrCommPosizedtlRepo;
//#IMPORT_SECTION#

@Service
@RequiredArgsConstructor
public class GR1940Service {

	private final ModelService modelService;
	private final GrCommPoRepo grCommPoRepo;
	private final GrCommPodtlRepo grCommPodtlRepo;
	private final GrCommPosizedtlRepo grCommPosizedtlRepo;
	private final CommonService commonService;

	@Transactional
	public GrCommPodtl grCommPodtlSingle(GrCommPodtl data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grCommPodtlRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grCommPodtlRepo, data);
		}
		if (data.GR_COMM_POSIZEDTL != null) {
			data.GR_COMM_POSIZEDTL = modelService.saveDtls(grCommPosizedtlRepo, data, data.GR_COMM_POSIZEDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grCommPodtlRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrCommPo grCommPoSingle(GrCommPo data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grCommPoRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grCommPoRepo, data);
		}
		if (data.GR_COMM_PODTL != null) {
			data.GR_COMM_PODTL = modelService.saveDtls(grCommPodtlRepo, data, data.GR_COMM_PODTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grCommPoRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<GrCommPosizedtl> grCommPosizedtlList(List<GrCommPosizedtl> data) {
		return modelService.saveDtls(grCommPosizedtlRepo, data);
	}

	@Transactional
	public Map<String, Object> saveGrCommPo(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrCommPo.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrCommPo master = objectMapper.convertValue(masterData, GrCommPo.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(grCommPoRepo, master);

			request.put(commonService.getPkName(GrCommPo.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrCommPo.class, masterData);
		}

		if (request.get("GR_COMM_PODTL") != null) {
			List<Map<String, Object>> list = saveGrCommPodtl(master,
					(List<Map<String, Object>>) request.get("GR_COMM_PODTL"), GrCommPodtl.class);

			request.put("GR_COMM_PODTL", list);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			grCommPoRepo.deleteById(master.pickNo());
		}

		return request;
	}

	public <M extends Model, N extends Model> List<Map<String, Object>> saveGrCommPodtl(GrCommPo master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrCommPodtl dtl = objectMapper.convertValue(dtlData, GrCommPodtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.COMM_PO_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(grCommPodtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("COMM_PO_NO", dtl.COMM_PO_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}

			if (data.get("GR_COMM_POSIZEDTL") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(grCommPosizedtlRepo, dtl,
						(List<Map<String, Object>>) data.get("GR_COMM_POSIZEDTL"), GrCommPosizedtl.class);

				data.put("GR_COMM_POSIZEDTL", list);
			}
			responseList.add(data);

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grCommPodtlRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

}
