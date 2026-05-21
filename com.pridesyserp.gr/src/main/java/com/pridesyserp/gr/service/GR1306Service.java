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
import com.pridesyserp.gr.jpa.repo.GrBookingitemRepo;
import com.pridesyserp.gr.dao.GR1306Dao;
import com.pridesyserp.gr.jpa.entity.GrBooking;
import com.pridesyserp.gr.jpa.entity.GrBookingacc;
import com.pridesyserp.gr.jpa.repo.GrBookingRepo;
import com.pridesyserp.gr.jpa.entity.GrBookingorder;
import com.pridesyserp.gr.jpa.entity.GrUtilizationPlan;
import com.pridesyserp.gr.jpa.repo.GrBookingorderRepo;
import com.pridesyserp.gr.jpa.repo.GrUtilizationPlanRepo;
import com.pridesyserp.gr.jpa.entity.GrBookingfab;
import com.pridesyserp.gr.jpa.repo.GrBookingfabRepo;
import com.pridesyserp.gr.jpa.entity.GrBookingfabdtl;
import com.pridesyserp.gr.jpa.entity.GrBookingitem;
import com.pridesyserp.gr.jpa.repo.GrBookingfabdtlRepo;

@Service
public class GR1306Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrBookingRepo grBookingRepo;

	@Autowired
	GrBookingitemRepo grBookingitemRepo;

	@Autowired
	GrBookingorderRepo grBookingorderRepo;

	@Autowired
	GrBookingfabRepo grBookingfabRepo;

	@Autowired
	GrBookingfabdtlRepo grBookingfabdtlRepo;

	@Autowired
	private GrUtilizationPlanRepo utilizationPlanRepo;

	@Autowired
	private CommonService commonService;

	@Autowired
	SpRepo spRepo;
	
	@Autowired
	GR1306Dao dao;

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
			grBookingRepo.flush();

			request.put(commonService.getPkName(GrBooking.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			request.put("BOOKING_ID", id);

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
			grBookingRepo.flush();
		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveBookingItemDtls(GrBooking master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrBookingitem dtl = objectMapper.convertValue(dtlData, GrBookingitem.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.BOOKING_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(grBookingitemRepo, dtl);
				grBookingitemRepo.flush();

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("BOOKING_NO", dtl.BOOKING_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
			}
			if (data.get("GR_BOOKINGFAB") != null) {
				List<Map<String, Object>> list = saveGrBookingfabDtls(dtl,
						(List<Map<String, Object>>) data.get("GR_BOOKINGFAB"), GrBookingfab.class);

				data.put("GR_BOOKINGFAB", list);
			}
			if (data.get("GR_BOOKINGORDER") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(grBookingorderRepo, dtl,
						(List<Map<String, Object>>) data.get("GR_BOOKINGORDER"), GrBookingorder.class);

				data.put("GR_BOOKINGORDER", list);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grBookingitemRepo.deleteById(dtl.pickNo());
				grBookingitemRepo.flush();
			}
			
			responseList.add(data);
		}
		
		return responseList;
	}
	
	
	private <M extends Model, N extends Model> List<Map<String, Object>> saveGrBookingfabDtls(GrBookingitem itemDtl,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrBookingfab fabDtl = objectMapper.convertValue(dtlData, GrBookingfab.class);

			if (fabDtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				fabDtl.BOOKINGITEM_NO = itemDtl.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(fabDtl);
				fabDtl = modelService.save(grBookingfabRepo, fabDtl);
				grBookingfabRepo.flush();

				data.put(commonService.getPkName(entityClass), fabDtl.pickNo());
				data.put("BOOKINGITEM_NO", fabDtl.BOOKINGITEM_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (fabDtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dao.gr1306RcvRateUpdate(data);
				commonService.updateBySqlQueryForDynamicJson(fabDtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (fabDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grBookingfabRepo.deleteById(fabDtl.pickNo());
				grBookingfabRepo.flush();
			}
		}
		return responseList;
	}

	@Transactional
	public List<GrBookingorder> grBookingorderList(List<GrBookingorder> data) {
		return modelService.saveDtls(grBookingorderRepo, data);
	}

	@Transactional
	public List<GrBookingfab> grBookingfabList(List<GrBookingfab> data) {
		return modelService.saveDtls(grBookingfabRepo, data);
	}

	@Transactional
	public List<GrBookingfabdtl> grBookingfabdtlList(List<GrBookingfabdtl> data) {
		return modelService.saveDtls(grBookingfabdtlRepo, data);
	}

	public List<Map<String, Object>> saveGrUtilizationPlanList(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(utilizationPlanRepo, request,
				GrUtilizationPlan.class);
		return response;
	}

}
