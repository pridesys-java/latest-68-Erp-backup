package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrBooking;
import com.pridesyserp.gr.jpa.repo.GrBookingRepo;
import com.pridesyserp.gr.jpa.repo.GrBookingmanualRepo;
//#IMPORT_SECTION#

@Service
public class GR1312Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrBookingRepo grBookingRepo;

	@Autowired
	GrBookingmanualRepo grBookingmanualRepo;

	@Transactional
	public GrBooking grBookingSingle(GrBooking data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grBookingRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data.BOOKING_ID = grBookingRepo.getId();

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

	// #API_SECTION#

}
