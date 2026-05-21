/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1005Dao;
import com.pridesyserp.hr.jpa.entity.HrSchedulepol;
import com.pridesyserp.hr.jpa.repo.HrSchedulepolRepo;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1005 Roster Process
 */
@Service
public class HR1005Service {

	@Autowired
	AuthService auth;
	@Autowired
	HrSchedulepolRepo masterRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	SpRepo spRepo;

	@Autowired
	HR1005Dao dao;

	@Transactional
	public List<Map<String, Object>> save(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> response = modelService.saveDtl(masterRepo, masterList, HrSchedulepol.class);
		return response;
	}

	public List<HrSchedulepol> processAttnSchedule(List<HrSchedulepol> masterList) {

		for (HrSchedulepol hrHrSchedulepol : masterList) {
			try {
				this.processTransfer(hrHrSchedulepol);

			} catch (Exception e) {
			}

		}

		return masterList;

	}

	@Transactional
	public void processTransfer(HrSchedulepol hrSchedulepol) {

	}

	// need
	@Transactional
	public List<HrSchedulepol> rosterCreateManually(List<HrSchedulepol> master) {

		master = dao.rosterCreateManually(master);

		return master;
	}

	// need
	@Transactional
	public List<HrSchedulepol> syncHoliday(List<HrSchedulepol> master) {
		for (int i = 0; i < master.size(); i++) {
			HrSchedulepol data = master.get(i);
//        for (HrSchedulepol data : master) {
			data = dao.syncHoliday(data);
			master.set(i, data);
		}
		return master;
	}

//need
	public HrSchedulepol processAutomatically(HrSchedulepol data) {

		data = dao.processAutomatically(data);

		return data;
	}

//need
	public HrSchedulepol createSchedule(HrSchedulepol master) {
		master = dao.createSchedule(master);

		return master;
	}

	// Date ++
	private Date addOneDay(Date date) {
		Calendar c = Calendar.getInstance();
		c.setTime(date);
		c.add(Calendar.DATE, 1); // number of days to add
		java.util.Date d = c.getTime();
		return new java.sql.Date(d.getTime());
	}

	private String getDayShortName(Date date) {
		return new java.util.Date(date.getTime()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
				.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.US).toUpperCase();
	}

	@Transactional
	public Map<String, Object> updateDayStatSync(List<HrSchedulepol> ListData) {

		Map<String, Object> resultList = new HashMap<>();

		for (HrSchedulepol data : ListData) {
			if (data.EMP_NO != null && data.CAL_DT != null) {
				try {
					masterRepo.updateSchedulePol(data.EMP_NO, data.CAL_DT);
					masterRepo.updateDayStatSync(data.EMP_NO, data.CAL_DT);
				} catch (Exception e) {
					resultList.put("Error: ", e.getMessage());
				}
			}
			resultList.put("Success data:", data);
		}

		return resultList;
	}

}
