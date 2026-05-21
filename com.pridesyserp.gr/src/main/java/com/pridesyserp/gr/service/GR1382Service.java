package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryaccdtl;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryaccdtlRepo;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryitem;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryaccRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryfabRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryitemRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryorderRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquirysuppRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquirytermsRepo;
import com.pridesyserp.gr.dao.GR1382Dao;
import com.pridesyserp.gr.jpa.entity.GrSupinqtermstemplate;
import com.pridesyserp.gr.jpa.entity.GrSupinqtermstemplatedtl;
import com.pridesyserp.gr.jpa.entity.GrSupinquiry;
import com.pridesyserp.gr.jpa.repo.GrSupinqtermstemplateRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinqtermstemplatedtlRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinquiryRepo;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryorder;
import com.pridesyserp.gr.jpa.entity.GrSupinquirysupp;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryterms;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryacc;

@Service
public class GR1382Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrSupinquiryaccdtlRepo grSupinquiryaccdtlRepo;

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
	GrSupinquiryaccRepo supinquiryaccRepo;

	@Autowired
	private CommonService commonService;

	@Autowired
	private SpRepo spRepo;

	@Autowired
	GR1382Dao dao;

	@Autowired
	GrSupinquirytermsRepo grSupinquirytermsRepo;

	@Autowired
	GrSupinqtermstemplateRepo grSupinqtermstemplateRepo;

	@Autowired
	GrSupinqtermstemplatedtlRepo grSupinqtermstemplatedtlRepo;

	@Transactional
	public GrSupinquiryaccdtl grSupinquiryaccdtlSingle(GrSupinquiryaccdtl data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grSupinquiryaccdtlRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grSupinquiryaccdtlRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grSupinquiryaccdtlRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<GrSupinquiryaccdtl> grSupinquiryaccdtlList(List<GrSupinquiryaccdtl> data) {
		return modelService.saveDtls(grSupinquiryaccdtlRepo, data);
	}

	@Transactional
	public GrSupinquiry grSupinquirySupSingle(GrSupinquiry data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grSupinquiryRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grSupinquiryRepo, data);
		}
		if (data.GR_SUPINQUIRYSUPP != null) {
			data.GR_SUPINQUIRYSUPP = modelService.saveDtls(grSupinquirysuppRepo, data, data.GR_SUPINQUIRYSUPP);
		}
		if (data.GR_SUPINQUIRYITEM != null) {
			data.GR_SUPINQUIRYITEM = modelService.saveDtls(grSupinquiryitemRepo, data, data.GR_SUPINQUIRYITEM);

			for (GrSupinquiryitem supinquiryitem : data.GR_SUPINQUIRYITEM) {
				supinquiryitem.GR_SUPINQUIRYORDER = modelService.saveDtls(grSupinquiryorderRepo, supinquiryitem,
						supinquiryitem.GR_SUPINQUIRYORDER);
			}

			for (GrSupinquiryitem supinquiryitem : data.GR_SUPINQUIRYITEM) {
				supinquiryitem.GR_SUPINQUIRYACC = modelService.saveDtls(supinquiryaccRepo, supinquiryitem,
						supinquiryitem.GR_SUPINQUIRYACC);

			}
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grSupinquiryRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrSupinquiry grSupinquirySingle(GrSupinquiry data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grSupinquiryRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grSupinquiryRepo, data);
		}
		if (data.GR_SUPINQUIRYITEM != null) {
			data.GR_SUPINQUIRYITEM = modelService.saveDtls(grSupinquiryitemRepo, data, data.GR_SUPINQUIRYITEM);
		}
		if (data.GR_SUPINQUIRYSUPP != null) {
			data.GR_SUPINQUIRYSUPP = modelService.saveDtls(grSupinquirysuppRepo, data, data.GR_SUPINQUIRYSUPP);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grSupinquiryRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<GrSupinquiryorder> grSupinorderList(List<GrSupinquiryorder> data) {
		return modelService.saveDtls(grSupinquiryorderRepo, data);
	}

	@Autowired
	GrSupinquiryaccRepo grSupinquiryaccRepo;

	@Transactional
	public List<GrSupinquiryacc> grSupinquiraccList(List<GrSupinquiryacc> data) {
		return modelService.saveDtls(grSupinquiryaccRepo, data);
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
			request.put("SUPINQUIRY_ID", master.SUPINQUIRY_ID);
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

			if (data.get("GR_SUPINQUIRYACC") != null) {
				List<Map<String, Object>> dtlLists = modelService.saveDtl(supinquiryaccRepo, itemDtl,
						(List<Map<String, Object>>) data.get("GR_SUPINQUIRYACC"), GrSupinquiryacc.class);

				data.put("GR_SUPINQUIRYACC", dtlLists);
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
