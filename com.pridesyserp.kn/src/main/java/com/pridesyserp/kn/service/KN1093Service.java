/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.jpa.repo.KnBookingRepo;
import com.pridesyserp.kn.jpa.repo.KnBookingmanualRepo;
import lombok.RequiredArgsConstructor;

import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class KN1093Service {

	private final ModelService modelService;

	private final AuthService authService;

	private final SpRepo spRepo;

	private final KnBookingRepo knBookingRepo;

	private final KnBookingmanualRepo knBookingmanualRepo;

	@Transactional
	public KnGrBooking saveGrBooking(KnGrBooking data) {

		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {

			modelService.bindAccessInfoWithNoWhenInsert(data);

			java.util.Date utilDate = new java.util.Date();
			Date sqlDate = new Date(utilDate.getTime());

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("P_TABLE", "GR_BOOKING");
			map.put("P_COLUMNN", "BOOKING_ID");
			map.put("P_DATE", sqlDate);
			map.put("P_PARENT_NO", null);
			map.put("P_PARENT_COLUMN", null);
			map.put("P_STATIC_PREFIX", authService.getCompanyNo());
			map.put("G_COMPANY_NO", authService.getCompanyNo());
			map.put("G_USER_NO", authService.getUserNo());

			String bookingId = spRepo.callFunctionString("FG_SA_COMM_ID_GENERATE", map);
			data.BOOKING_ID = bookingId;

			data = modelService.save(knBookingRepo, data);

		} else if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {

			data = modelService.save(knBookingRepo, data);

		}

		if (data.GR_BOOKINGMANUAL != null) {

			data.GR_BOOKINGMANUAL = modelService.saveDtls(knBookingmanualRepo, data, data.GR_BOOKINGMANUAL);

		}

		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {

			data.GR_BOOKINGMANUAL = knBookingmanualRepo.existsByBookingNo(data.BOOKING_NO);

			if (data.GR_BOOKINGMANUAL.size() > 0) {

				data.BOOKING_ID = "KN1093NotDelete";

			} else {
				knBookingRepo.deleteById(data.BOOKING_NO);
			}

		}

		return data;
	}

}
