/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrServiceItem;
import com.pridesyserp.hr.jpa.entity.HrServicesMst;
import com.pridesyserp.hr.jpa.repo.HrServiceItemRepo;
import com.pridesyserp.hr.jpa.repo.HrServicesDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrServicesMstRepo;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1146Service {

	@Autowired
	AuthService auth;
	@Autowired
	HrServicesMstRepo masterRepo;

	@Autowired
	HrServicesDtlRepo dtlRepo;

	@Autowired
	ModelService modelService;

	@Autowired
	HrServiceItemRepo itemRepo;

	@Transactional
	public HrServicesMst saveService(HrServicesMst master) {

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);

			master.COMPANY_NO = auth.getCompanyNo();
			master.STATUS_NO = 0L;
			master.REQ_STATUS = "P";
			master.SERVICES_DATE = master.SERVICES_DATE == null ? Date.valueOf(LocalDate.now()) : master.SERVICES_DATE;

			LocalDate dateToFormat = (master.SERVICES_DATE != null) ? master.SERVICES_DATE.toLocalDate()
					: LocalDate.now();
			String formattedDate = dateToFormat.format(DateTimeFormatter.ofPattern("yyMMdd"));
			master.SERVICES_ID = "REQ-" + formattedDate + master.SERVICES_NO;

			master = modelService.save(masterRepo, master);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
		}

		if (master.DTL_LIST != null) {
			master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
		}
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return master;
	}

	@Transactional
	public List<HrServiceItem> saveItems(List<HrServiceItem> masterList) {

		return modelService.saveDtls(itemRepo, masterList);
	}

	@Transactional
	public boolean delete(Long serviceNo) {
		dtlRepo.delete(serviceNo);
		masterRepo.deleteById(serviceNo);
		return true;
	}

}
