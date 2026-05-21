package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.dao.GR1357Dao;
import com.pridesyserp.gr.dao.GR1358Dao;
import com.pridesyserp.gr.jpa.entity.GrBooking;
import com.pridesyserp.gr.jpa.repo.GrBookingRepo;
import com.pridesyserp.gr.jpa.repo.GrBookingaccRepo;
//#IMPORT_SECTION#
import com.pridesyserp.gr.jpa.repo.GrBookingfabRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1357Service {

	private final ModelService modelService;
	private final GrBookingRepo grBookingRepo;
	private final GrBookingaccRepo grBookingaccRepo;
	private final GR1357Dao dao;

	@Transactional
	public GrBooking grBookingSingle(GrBooking data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grBookingRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);

			Map result = dao.gr1357BookingPreInsert(data);
			data.BOOKING_ID = result.get("P_OUT_BOOKING_ID") != null ? String.valueOf(result.get("P_OUT_BOOKING_ID"))
					: null;
			data.CURRENCY_NO = result.get("P_OUT_CURRENCY_NO") != null
					? Long.parseLong(result.get("P_OUT_CURRENCY_NO").toString())
					: null;

			data = modelService.save(grBookingRepo, data);
		}
		if (data.GR_BOOKINGACC != null) {
			data.GR_BOOKINGACC = modelService.saveDtls(grBookingaccRepo, data, data.GR_BOOKINGACC);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grBookingRepo.deleteById(data.pickNo());
		}
		return data;
	}

}
