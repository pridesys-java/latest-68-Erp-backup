package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrInquiry;
import com.pridesyserp.gr.jpa.entity.GrInquiryactivity;
import com.pridesyserp.gr.jpa.entity.GrInquirydtl;
import com.pridesyserp.gr.jpa.repo.GrInquiryRepo;
import com.pridesyserp.gr.jpa.repo.GrInquirydtlRepo;
import com.pridesyserp.gr.jpa.repo.GrInquirytrimsRepo;
import lombok.RequiredArgsConstructor;
import com.pridesyserp.gr.jpa.repo.GrInquiryactivityRepo;
import com.pridesyserp.gr.jpa.entity.GrInquiryreminduser;
import com.pridesyserp.gr.jpa.entity.GrInquirytrims;
import com.pridesyserp.gr.jpa.repo.GrInquiryreminduserRepo;

@Service
@RequiredArgsConstructor
public class GR1457Service {

	private final ModelService modelService;
	private final GrInquiryRepo masterRepo;
	private final GrInquirydtlRepo grInquirydtlRepo;
	private final GrInquirytrimsRepo grInquirytrimsRepo;
	private final GrInquiryactivityRepo grInquiryactivityRepo;
	private final CommonService commonService;
	private final SpRepo spRepo;
	private final GrInquiryreminduserRepo grInquiryreminduserRepo;

	@Transactional
	public Map<String, Object> grInquirySingle(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrInquiry.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrInquiry master = objectMapper.convertValue(masterData, GrInquiry.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);

			Map<String, Object> param = new HashMap<>();
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
			String fd = sdf.format(master.INQUIRY_DATE);
			java.util.Date utilDate = null;
			try {
				utilDate = sdf.parse(fd);
				java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
				param.put("P_INQUIRY_DATE", sqlDate);
			} catch (ParseException e) {
				e.printStackTrace();
			}

			master.INQUIRY_ID = spRepo.callFunctionString("FG_GR1457_INQUIRY_ID", param);

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(GrInquiry.class), master.pickNo());
			request.put("INQUIRY_ID", master.INQUIRY_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrInquiry.class, masterData);
		}

		if (request.get("GR_INQUIRYDTL") != null) {
			List<Map<String, Object>> dtlList = saveInqueryDtl(master,
					(List<Map<String, Object>>) request.get("GR_INQUIRYDTL"), GrInquirydtl.class);

			request.put("GR_INQUIRYDTL", dtlList);
		}
		if (request.get("GR_INQUIRYACTIVITY") != null) {
			List<Map<String, Object>> dtlList = saveInqueryActivity(master,
					(List<Map<String, Object>>) request.get("GR_INQUIRYACTIVITY"), GrInquiryactivity.class);

			request.put("GR_INQUIRYACTIVITY", dtlList);
		}
		if (request.get("GR_INQUIRYTRIMS") != null) {
			List<Map<String, Object>> dtlList = saveInqueryTrims(master,
					(List<Map<String, Object>>) request.get("GR_INQUIRYTRIMS"), GrInquirytrims.class);

			request.put("GR_INQUIRYTRIMS", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveInqueryDtl(GrInquiry master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrInquirydtl dtl = objectMapper.convertValue(dtlData, GrInquirydtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				Map<String, Object> param = new HashMap<>();
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
				String fd = sdf.format(master.INQUIRY_DATE);
				java.util.Date utilDate = null;
				try {
					utilDate = sdf.parse(fd);
					java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
					param.put("P_INQUIRY_DATE", sqlDate);
				} catch (ParseException e) {
					e.printStackTrace();
				}

				dtl.INQUIRYDTL_ID = spRepo.callFunctionString("FG_GR1457_INQDTL_ID", param);
				dtl.INQUIRY_NO = master.INQUIRY_NO;

				dtl = modelService.save(grInquirydtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("INQUIRY_NO", dtl.INQUIRY_NO);
				data.put("INQUIRYDTL_ID", dtl.INQUIRYDTL_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grInquirydtlRepo.delete(dtl);
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveInqueryActivity(GrInquiry master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrInquiryactivity dtl = objectMapper.convertValue(dtlData, GrInquiryactivity.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				Map<String, Object> param = new HashMap<>();
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
				String fd = sdf.format(master.INQUIRY_DATE);
				java.util.Date utilDate = null;
				try {
					utilDate = sdf.parse(fd);
					java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
					param.put("P_INQUIRY_DATE", sqlDate);
				} catch (ParseException e) {
					e.printStackTrace();
				}

				dtl.INQUIRYACTIVITY_ID = spRepo.callFunctionString("FG_GR1457_ACTIVITY_ID", param);
				dtl.INQUIRY_NO = master.INQUIRY_NO;

				dtl = modelService.save(grInquiryactivityRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("INQUIRY_NO", dtl.INQUIRY_NO);
				data.put("INQUIRYACTIVITY_ID", dtl.INQUIRYACTIVITY_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grInquiryactivityRepo.delete(dtl);
			}
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveInqueryTrims(GrInquiry master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrInquirytrims dtl = objectMapper.convertValue(dtlData, GrInquirytrims.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				Map<String, Object> param = new HashMap<>();
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
				String fd = sdf.format(master.INQUIRY_DATE);
				java.util.Date utilDate = null;
				try {
					utilDate = sdf.parse(fd);
					java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
					param.put("P_INQUIRY_DATE", sqlDate);
				} catch (ParseException e) {
					e.printStackTrace();
				}

				dtl.INQUIRYTRIMS_ID = spRepo.callFunctionString("FG_GR1457_TRIMS_ID", param);
				dtl.INQUIRY_NO = master.INQUIRY_NO;

				dtl = modelService.save(grInquirytrimsRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("INQUIRY_NO", dtl.INQUIRY_NO);
				data.put("INQUIRYTRIMS_ID", dtl.INQUIRYTRIMS_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grInquirytrimsRepo.delete(dtl);
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> grInquiryreminduserList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(grInquiryreminduserRepo, data,
				GrInquiryreminduser.class);
		return response;
	}

	@Transactional
	public Map<String, Object> grinquiRyremindUser(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrInquiryactivity.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrInquiryactivity master = objectMapper.convertValue(masterData, GrInquiryactivity.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrInquiryactivity.class, masterData);
		}

		if (request.get("GR_INQUIRYREMINDUSER") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grInquiryreminduserRepo, master,
					(List<Map<String, Object>>) request.get("GR_INQUIRYREMINDUSER"), GrInquiryreminduser.class, true);

			request.put("GR_INQUIRYREMINDUSER", dtlList);
		}

		return request;
	}
}
