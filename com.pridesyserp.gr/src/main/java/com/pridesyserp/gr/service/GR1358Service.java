package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.Map;
import com.pridesyserp.gr.dao.GR1358Dao;
import com.pridesyserp.gr.jpa.entity.GrBooking;
import com.pridesyserp.gr.jpa.repo.GrBookingRepo;
import com.pridesyserp.gr.jpa.repo.GrBookingfabRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1358Service {

	private final ModelService modelService;
	private final GrBookingRepo grBookingRepo;
	private final GrBookingfabRepo grBookingfabRepo;
	private final GR1358Dao dao;

	@Transactional
	public GrBooking grBookingSingle(GrBooking data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grBookingRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			Map result = dao.gr1358BookingPreInsert(data);
			data.BOOKING_ID = result.get("P_OUT_BOOKING_ID") != null ? String.valueOf(result.get("P_OUT_BOOKING_ID"))
					: null;
			data.CURRENCY_NO = result.get("P_OUT_CURRENCY_NO") != null
					? Long.parseLong(result.get("P_OUT_CURRENCY_NO").toString())
					: null;

			data = modelService.save(grBookingRepo, data);
		}
		if (data.GR_BOOKINGFAB != null) {
			data.GR_BOOKINGFAB = modelService.saveDtls(grBookingfabRepo, data, data.GR_BOOKINGFAB);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grBookingRepo.deleteById(data.pickNo());
		}
		return data;
	}

}
