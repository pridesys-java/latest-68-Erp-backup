package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrBooking;
import com.pridesyserp.gr.jpa.entity.GrBookingmanual;
import com.pridesyserp.gr.jpa.repo.GrBookingRepo;
import com.pridesyserp.gr.jpa.repo.GrBookingmanualRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1307Service {

	private final ModelService modelService;
	private final GrBookingRepo grBookingRepo;
	private final GrBookingmanualRepo grBookingmanualRepo;
	private final CommonService commonService;

	@Transactional
	public GrBooking grBookingSingle(GrBooking data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grBookingRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grBookingRepo, data);
		}
		if (data.GR_BOOKINGMANUAL != null) {
			data.GR_BOOKINGMANUAL = modelService.saveDtls(grBookingmanualRepo, data, data.GR_BOOKINGMANUAL);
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
			String id = grBookingRepo.getId();
			master.BOOKING_ID = id;

			master = modelService.save(grBookingRepo, master);

			request.put(commonService.getPkName(GrBooking.class), master.pickNo());
			request.put("BOOKING_ID", master.BOOKING_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrBooking.class, masterData);
		}

		if (request.get("GR_BOOKINGMANUAL") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(grBookingmanualRepo, master,
					(List<Map<String, Object>>) request.get("GR_BOOKINGMANUAL"), GrBookingmanual.class);

			request.put("GR_BOOKINGMANUAL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			grBookingRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
