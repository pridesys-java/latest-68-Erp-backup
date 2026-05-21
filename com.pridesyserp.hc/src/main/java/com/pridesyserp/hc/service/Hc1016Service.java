package com.pridesyserp.hc.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hc.jpa.entity.HcOrderCountrydtl;
import com.pridesyserp.hc.jpa.entity.HcOrder;
import com.pridesyserp.hc.jpa.entity.HcOrderdtl;
import com.pridesyserp.hc.jpa.entity.HcOrderdtlprocess;
import com.pridesyserp.hc.jpa.entity.HcOrderterms;
import com.pridesyserp.hc.jpa.entity.PrProcesstemplate;
import com.pridesyserp.hc.jpa.entity.PrProcesstemplatedtl;
import com.pridesyserp.hc.jpa.repo.HcOrderCountrydtlRepo;
import com.pridesyserp.hc.jpa.repo.HcOrderRepo;
import com.pridesyserp.hc.jpa.repo.HcOrderdtlRepo;
import com.pridesyserp.hc.jpa.repo.HcOrderdtlprocessRepo;
import com.pridesyserp.hc.jpa.repo.HcOrdertermsRepo;
import com.pridesyserp.hc.jpa.repo.HcPrProcesstemplateRepo;
import com.pridesyserp.hc.jpa.repo.HcPrProcesstemplatedtlRepo;

import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Hc1016Service {

	private final ModelService modelService;
	private final HcOrderRepo masterRepo;
	private final HcOrderdtlRepo dtlRepo;
	private final HcOrderCountrydtlRepo countrydtlRepo;
	private final HcOrderdtlprocessRepo processRepo;
	private final HcPrProcesstemplateRepo templateRepo;
	private final HcPrProcesstemplatedtlRepo templatedtlRepo;

	private final HcOrdertermsRepo termsRepo;

	private final CommonService commonService;
	private final KeyDao keyDao;

	@Transactional
	public Map<String, Object> saveHcOrder(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, HcOrder.class);
		ObjectMapper objectMapper = new ObjectMapper();
		HcOrder master = objectMapper.convertValue(masterData, HcOrder.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			String id = keyDao.getNewId("HC_ORDER", "ORDER_ID", String.valueOf(master.ORDER_DATE), null, null, null);
			master.ORDER_ID = id;

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(HcOrder.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("ORDER_ID", master.ORDER_ID);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HcOrder.class, masterData);
		}

		if (request.get("HC_ORDERDTL") != null) {
			List<Map<String, Object>> dtlList = saveHcOrderdtl(master,
					(List<Map<String, Object>>) request.get("HC_ORDERDTL"), HcOrderdtl.class);

			request.put("HC_ORDERDTL", dtlList);
		}

		if (request.get("HC_ORDERTERMS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(termsRepo, master,
					(List<Map<String, Object>>) request.get("HC_ORDERTERMS"), HcOrderterms.class);

			request.put("HC_ORDERTERMS", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveHcOrderdtl(HcOrder master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			HcOrderdtl dtl = objectMapper.convertValue(dtlData, HcOrderdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.ORDER_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("ORDER_NO", dtl.ORDER_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}

			if (data.get("HC_ORDERCOUNTRYDTL") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(countrydtlRepo, dtl,
						(List<Map<String, Object>>) data.get("HC_ORDERCOUNTRYDTL"), HcOrderCountrydtl.class);

				data.put("HC_ORDERCOUNTRYDTL", list);
			}

			if (data.get("HC_ORDERDTLPROCESS") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(processRepo, dtl,
						(List<Map<String, Object>>) data.get("HC_ORDERDTLPROCESS"), HcOrderdtlprocess.class);

				data.put("HC_ORDERDTLPROCESS", list);
			}
			responseList.add(data);

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

	public List<Map<String, Object>> saveHcProcessTemplate(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, PrProcesstemplate.class);
			PrProcesstemplate dtl = objectMapper.convertValue(dtlData, PrProcesstemplate.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(templateRepo, dtl);

				data.put(commonService.getPkName(PrProcesstemplate.class), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), PrProcesstemplate.class, dtlData);
			}

			if (data.get("HC_PROCESSTEMPLATEDTL") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(templatedtlRepo, dtl,
						(List<Map<String, Object>>) data.get("HC_PROCESSTEMPLATEDTL"), PrProcesstemplatedtl.class);

				data.put("HC_PROCESSTEMPLATEDTL", list);
			}
			responseList.add(data);

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				templateRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}
}
