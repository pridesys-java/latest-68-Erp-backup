package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1381Dao;
import com.pridesyserp.gr.jpa.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.repo.GrSupinquirysuppRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquirytermsRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryitemRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinqtermstemplateRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinqtermstemplatedtlRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryorderRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryfabRepo;

@Service
public class GR1381Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrSupinquiryRepo grSupinquiryRepo;

	@Autowired
	GrSupinquirysuppRepo grSupinquirysuppRepo;

	@Autowired
	GrSupinquiryitemRepo grSupinquiryitemRepo;

	@Autowired
	GrSupinquiryorderRepo grSupinquiryorderRepo;

	@Autowired
	GrSupinquiryfabRepo grSupinquiryfabRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	GR1381Dao dao;

	@Autowired
	private CommonService commonService;

	@Autowired
	GrSupinquirytermsRepo grSupinquirytermsRepo;

	@Autowired
	GrSupinqtermstemplateRepo grSupinqtermstemplateRepo;

	@Autowired
	GrSupinqtermstemplatedtlRepo grSupinqtermstemplatedtlRepo;

	@Transactional
	public Map<String, Object> grSupinquirySingle(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrSupinquiry.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrSupinquiry master = objectMapper.convertValue(masterData, GrSupinquiry.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrSupinquiry.class, masterData);
		}
		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> param = new HashMap<>();
			param.put("P_OUR_REF", masterData.get("OUR_REF"));
			Map qtnMap = spRepo.callProcedure("PG_GR1381_INQUIRY_ID_GENERATE", param);
			if (qtnMap != null && qtnMap.get("P_SUPINQUIRY_ID") != null) {
				master.SUPINQUIRY_ID = String.valueOf(qtnMap.get("P_SUPINQUIRY_ID"));
			}

			master = modelService.save(grSupinquiryRepo, master);

			request.put(commonService.getPkName(GrSupinquiry.class), master.pickNo());
			request.put("SUPINQUIRY_ID", master.SUPINQUIRY_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		}

		if (request.get("GR_SUPINQUIRYSUPP") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grSupinquirysuppRepo, master,
					(List<Map<String, Object>>) request.get("GR_SUPINQUIRYSUPP"), GrSupinquirysupp.class);

			request.put("GR_SUPINQUIRYSUPP", dtlList);
		}
		if (request.get("GR_SUPINQUIRYITEM") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grSupinquiryitemRepo, master,
					(List<Map<String, Object>>) request.get("GR_SUPINQUIRYITEM"), GrSupinquiryitem.class);

			request.put("GR_SUPINQUIRYITEM", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			grSupinquiryRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public List<GrSupinquiryorder> grSuppOrderList(List<GrSupinquiryorder> data) {
		return modelService.saveDtls(grSupinquiryorderRepo, data);
	}

	@Transactional
	public List<GrSupinquiryfab> grSupinquiryFabList(List<GrSupinquiryfab> data) {
		return modelService.saveDtls(grSupinquiryfabRepo, data);
	}

	@Transactional
	public Map<String, Object> saveGrSupinquiry(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrSupinquiry.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrSupinquiry master = objectMapper.convertValue(masterData, GrSupinquiry.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> param = new HashMap<>();
			param.put("P_OUR_REF", request.get("OUR_REF"));

			String id = spRepo.callFunctionString("FG_GR_COMM_SUPINQUIRY_ID", param);
			master.SUPINQUIRY_ID = id;

			master = modelService.save(grSupinquiryRepo, master);

			request.put(commonService.getPkName(GrSupinquiry.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrSupinquiry.class, masterData);
		}

		if (request.get("GR_SUPINQUIRYSUPP") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grSupinquirysuppRepo, master,
					(List<Map<String, Object>>) request.get("GR_SUPINQUIRYSUPP"), GrSupinquirysupp.class);

			request.put("GR_SUPINQUIRYSUPP", dtlList);
		}

		if (request.get("GR_SUPINQUIRYITEM") != null) {
			List<Map<String, Object>> dtlList = saveSupInquiryItemDtl(master,
					(List<Map<String, Object>>) request.get("GR_SUPINQUIRYITEM"), GrSupinquiryitem.class);

			request.put("GR_SUPINQUIRYITEM", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			grSupinquiryRepo.deleteById(master.pickNo());
		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveSupInquiryItemDtl(GrSupinquiry master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrSupinquiryitem itemDtl = objectMapper.convertValue(dtlData, GrSupinquiryitem.class);

			if (itemDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				itemDtl.SUPINQUIRY_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(itemDtl);

				itemDtl = modelService.save(grSupinquiryitemRepo, itemDtl);

				data.put(commonService.getPkName(entityClass), itemDtl.pickNo());
				data.put("SUPINQUIRY_NO", itemDtl.SUPINQUIRY_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);
			} else if (itemDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(itemDtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);
			}
			if (data.get("GR_SUPINQUIRYORDER") != null) {
				List<Map<String, Object>> dtlLists = saveSupInquiryOrderDtl(itemDtl,
						(List<Map<String, Object>>) data.get("GR_SUPINQUIRYORDER"), GrSupinquiryorder.class);

				data.put("GR_SUPINQUIRYORDER", dtlLists);
			}
			if (data.get("GR_SUPINQUIRYFAB") != null) {
				List<Map<String, Object>> dtlLists = modelService.saveDtl(grSupinquiryfabRepo, itemDtl,
						(List<Map<String, Object>>) data.get("GR_SUPINQUIRYFAB"), GrSupinquiryfab.class);

				data.put("GR_SUPINQUIRYFAB", dtlLists);
			}
			if (itemDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grSupinquiryitemRepo.deleteById(itemDtl.pickNo());
			}
			dao.suppInqueryAccDelete(itemDtl);
		}

		return responseList;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveSupInquiryOrderDtl(
			GrSupinquiryitem itemDtl, List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrSupinquiryorder orderDtl = objectMapper.convertValue(dtlData, GrSupinquiryorder.class);

			if (orderDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				orderDtl.SUPINQUIRYITEM_NO = itemDtl.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(orderDtl);

				orderDtl = modelService.save(grSupinquiryorderRepo, orderDtl);

				data.put(commonService.getPkName(entityClass), orderDtl.pickNo());
				data.put("SUPINQUIRYITEM_NO", orderDtl.SUPINQUIRYITEM_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);
			} else if (orderDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(orderDtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);
			} else if (orderDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.suppInqueryOrderPreDelete(orderDtl);
				grSupinquiryorderRepo.deleteById(orderDtl.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public List<GrSupinquiryterms> saveGrSupinquiryTermsList(List<GrSupinquiryterms> data) {
		return modelService.saveDtls(grSupinquirytermsRepo, data);
	}

	@Transactional
	public List<Map<String, Object>> saveGrSupinquiryTemplateList(List<Map<String, Object>> dataList) {

		for (Map<String, Object> data : dataList) {
			ObjectMapper objectMapper = new ObjectMapper();
			Map<String, Object> dtlData = modelService.filterByEntity(data, GrSupinqtermstemplate.class);
			GrSupinqtermstemplate master = objectMapper.convertValue(dtlData, GrSupinqtermstemplate.class);

			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(master);
				master = modelService.save(grSupinqtermstemplateRepo, master);
			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrSupinqtermstemplate.class,
						dtlData);
			}

			if (data.get("GR_SUPINQTERMSTEMPLATEDTL") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(grSupinqtermstemplatedtlRepo, master,
						(List<Map<String, Object>>) data.get("GR_SUPINQTERMSTEMPLATEDTL"),
						GrSupinqtermstemplatedtl.class);

				data.put("GR_SUPINQTERMSTEMPLATEDTL", list);

			}

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				grSupinqtermstemplateRepo.deleteById(master.pickNo());
			}
		}
		return dataList;
	}
}
