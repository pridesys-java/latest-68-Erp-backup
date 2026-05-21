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

import com.pridesyserp.gr.dao.GR1311Dao;
import com.pridesyserp.gr.jpa.entity.GrBooking;
import com.pridesyserp.gr.jpa.repo.GrBookingRepo;
import com.pridesyserp.gr.jpa.repo.GrBookingitemRepo;
import com.pridesyserp.gr.jpa.entity.GrBookingorder;
import com.pridesyserp.gr.jpa.entity.GrUtilizationPlan;
import com.pridesyserp.gr.jpa.repo.GrBookingorderRepo;
import com.pridesyserp.gr.jpa.repo.GrUtilizationPlanRepo;
import com.pridesyserp.gr.jpa.entity.GrBookingaccdtl;
import com.pridesyserp.gr.jpa.entity.GrBookingitem;
import com.pridesyserp.gr.jpa.repo.GrBookingaccdtlRepo;
import com.pridesyserp.gr.jpa.entity.GrBookingacc;
import com.pridesyserp.gr.jpa.repo.GrBookingaccRepo;
//#IMPORT_SECTION#

@Service
public class GR1311Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrBookingRepo grBookingRepo;

	@Autowired
	GrBookingitemRepo grBookingitemRepo;

	@Autowired
	GrBookingorderRepo grBookingorderRepo;

	@Autowired
	GrBookingaccRepo grBookingaccRepo;

	@Autowired
	GrBookingaccdtlRepo grBookingaccdtlRepo;

	@Autowired
	private GrUtilizationPlanRepo utilizationPlanRepo;

	@Autowired
	GR1311Dao dao;

	@Autowired
	private CommonService commonService;

	@Autowired
	SpRepo spRepo;

	@Transactional
	public GrBooking grBookingSingle(GrBooking data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grBookingRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grBookingRepo, data);
		}
		if (data.GR_BOOKINGITEM != null) {
			data.GR_BOOKINGITEM = modelService.saveDtls(grBookingitemRepo, data, data.GR_BOOKINGITEM);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grBookingRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public Map<String, Object> saveGrBooking(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrBooking.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrBooking master = objectMapper.convertValue(masterData, GrBooking.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> param = new HashMap<>();
			param.put("P_OUR_REF", request.get("OUR_REF"));
			String id = spRepo.callFunctionString("FG_GR_COMM_BOOKING_ID", param);
			master.BOOKING_ID = id;

			master = modelService.save(grBookingRepo, master);

			request.put(commonService.getPkName(GrBooking.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrBooking.class, masterData);
		}

		if (request.get("GR_BOOKINGITEM") != null) {
			List<Map<String, Object>> dtlList = saveBookingItemDtls(master,
					(List<Map<String, Object>>) request.get("GR_BOOKINGITEM"), GrBookingitem.class);

			request.put("GR_BOOKINGITEM", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			grBookingRepo.deleteById(master.pickNo());
		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveBookingItemDtls(GrBooking master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrBookingitem itemDtl = objectMapper.convertValue(dtlData, GrBookingitem.class);

			if (itemDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				itemDtl.BOOKING_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(itemDtl);
				itemDtl = modelService.save(grBookingitemRepo, itemDtl);

				data.put(commonService.getPkName(entityClass), itemDtl.pickNo());
				data.put("BOOKING_NO", itemDtl.BOOKING_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (itemDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(itemDtl.pickTableName(), entityClass, dtlData);
			}
			if (data.get("GR_BOOKINGACC") != null) {
				List<Map<String, Object>> list = saveGrBookingaccDtls(itemDtl,
						(List<Map<String, Object>>) data.get("GR_BOOKINGACC"), GrBookingacc.class);

				data.put("GR_BOOKINGACC", list);

			}
			if (data.get("GR_BOOKINGORDER") != null) {
				List<Map<String, Object>> list = saveGrBookingOrderdtl(itemDtl,
						(List<Map<String, Object>>) data.get("GR_BOOKINGORDER"), GrBookingorder.class);

				data.put("GR_BOOKINGORDER", list);
			}

			responseList.add(data);

			if (itemDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.gr1311BookingAccdtlDelete(itemDtl);
				grBookingitemRepo.deleteById(itemDtl.pickNo());
			}

		}

		return responseList;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveGrBookingaccDtls(GrBookingitem itemDtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrBookingacc accDtl = objectMapper.convertValue(dtlData, GrBookingacc.class);

			if (accDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				accDtl.BOOKINGITEM_NO = itemDtl.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(accDtl);
				accDtl = modelService.save(grBookingaccRepo, accDtl);
				grBookingaccRepo.flush();

				data.put(commonService.getPkName(entityClass), accDtl.pickNo());
				data.put("BOOKINGITEM_NO", accDtl.BOOKINGITEM_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (accDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dao.gr1311RcvRateUpdate(data);
				commonService.updateBySqlQueryForDynamicJson(accDtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (accDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grBookingaccRepo.deleteById(accDtl.pickNo());
				grBookingaccRepo.flush();
			}
		}
		return responseList;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveGrBookingOrderdtl(GrBookingitem itemDtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrBookingorder accDtl = objectMapper.convertValue(dtlData, GrBookingorder.class);

			if (accDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				accDtl.BOOKINGITEM_NO = itemDtl.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(accDtl);
				accDtl = modelService.save(grBookingorderRepo, accDtl);
				grBookingaccRepo.flush();

				data.put(commonService.getPkName(entityClass), accDtl.pickNo());
				data.put("BOOKINGITEM_NO", accDtl.BOOKINGITEM_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (accDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(accDtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (accDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grBookingorderRepo.deleteById(accDtl.pickNo());
				grBookingaccRepo.flush();
			}
		}
		return responseList;
	}

	@Transactional
	public List<GrBookingorder> grBookingorderList(List<GrBookingorder> data) {
		return modelService.saveDtls(grBookingorderRepo, data);
	}

	@Transactional
	public List<GrBookingaccdtl> grOrderaccdtlList(List<GrBookingaccdtl> data) {
		return modelService.saveDtls(grBookingaccdtlRepo, data);
	}

	@Transactional
	public List<GrBookingacc> grBookingaccList(List<GrBookingacc> data) {
		return modelService.saveDtls(grBookingaccRepo, data);
	}

	public List<Map<String, Object>> saveGrUtilizationPlanList(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(utilizationPlanRepo, request,
				GrUtilizationPlan.class);
		return response;
	}

	@Transactional
	public Map<String, Object> saveGrBookingOrder(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrBookingorder.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrBookingorder master = objectMapper.convertValue(masterData, GrBookingorder.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrBookingorder.class, masterData);
		}

		if (request.get("GR_BOOKINGACCDTL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grBookingaccdtlRepo, master,
					(List<Map<String, Object>>) request.get("GR_BOOKINGACCDTL"), GrBookingaccdtl.class);

			request.put("GR_BOOKINGACCDTL", dtlList);
		}

		return request;
	}
}
