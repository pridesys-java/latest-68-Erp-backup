/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1137Dao;
import com.pridesyserp.hr.dto.HR1137Dto;
import com.pridesyserp.hr.dto.HrCompanyDto;
import com.pridesyserp.hr.jpa.entity.BmPeriod;
import com.pridesyserp.hr.jpa.entity.HrBasicFormulaSetup;
import com.pridesyserp.hr.jpa.entity.HrDefaultSetup;
import com.pridesyserp.hr.jpa.entity.HrDocFormat;
import com.pridesyserp.hr.jpa.entity.HrHourcountdtl;
import com.pridesyserp.hr.jpa.entity.HrJobcardOuttime;
import com.pridesyserp.hr.jpa.entity.HrJoblocation;
import com.pridesyserp.hr.jpa.entity.HrOthourrange;
import com.pridesyserp.hr.jpa.entity.HrSalaryBank;
import com.pridesyserp.hr.jpa.entity.HrSalarylineDisplay;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.jpa.entity.HrWorkdaycntElement;
import com.pridesyserp.hr.jpa.repo.HrBasicFormulaSetupRepo;
import com.pridesyserp.hr.jpa.repo.HrDefaultSetupRepo;
import com.pridesyserp.hr.jpa.repo.HrDocFormatRepo;
import com.pridesyserp.hr.jpa.repo.HrHourcountdtlRepo;
import com.pridesyserp.hr.jpa.repo.HrJobcardOuttimeRepo;
import com.pridesyserp.hr.jpa.repo.HrJoblocationRepo;
import com.pridesyserp.hr.jpa.repo.HrOthourrangeRepo;
import com.pridesyserp.hr.jpa.repo.HrSalaryBankRepo;
import com.pridesyserp.hr.jpa.repo.HrSalarylineDisplayRepo;
import com.pridesyserp.hr.jpa.repo.HrTransferRepo;
import com.pridesyserp.hr.jpa.repo.HrWorkdaycntElementRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.pridesyserp.hr.jpa.repo.BmPeriodHrRepo;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1137Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	HrSalarylineDisplayRepo hrSalarylineDisplayRepo;
	@Autowired
	HrSalaryBankRepo hrSalaryBankRepo;
	@Autowired
	HrJobcardOuttimeRepo hrJobcardOuttimeRepo;
	@Autowired
	HrJoblocationRepo hrJoblocationRepo;
	@Autowired
	HrHourcountdtlRepo hrHourcountdtlRepo;

	@Autowired
	HrTransferRepo hrTransferRepo;

	@Autowired
	BmPeriodHrRepo bmPeriodRepo;

	@Autowired
	HrDocFormatRepo docFormatRepo;

	@Autowired
	HrOthourrangeRepo othourrangeRepo;
	@Autowired
	HrBasicFormulaSetupRepo basicFormulaSetupRepo;

	@Autowired
	HrWorkdaycntElementRepo workdaycntElementRepo;

	@Autowired
	HrDefaultSetupRepo hrDefaultSetupRepo;

	@Autowired
	HR1137Dao dao;

	public HR1137Dto saveItems(HR1137Dto dto) {
		modelService.bindAccessInfoWithNoWhenInsert(dto.hrSalaryLineDisplay);
		modelService.save(hrSalarylineDisplayRepo, dto.hrSalaryLineDisplay);

		modelService.bindAccessInfoWithNoWhenInsert(dto.hrSalaryBank);
		modelService.save(hrSalaryBankRepo, dto.hrSalaryBank);

		modelService.bindAccessInfoWithNoWhenInsert(dto.hrJobcardOuttime);
		modelService.save(hrJobcardOuttimeRepo, dto.hrJobcardOuttime);

		modelService.bindAccessInfoWithNoWhenInsert(dto.hrJoblocation);
		modelService.save(hrJoblocationRepo, dto.hrJoblocation);

		modelService.bindAccessInfoWithNoWhenInsert(dto.hrHourcountdtl);
		modelService.save(hrHourcountdtlRepo, dto.hrHourcountdtl);

		return dto;
	}

	@Transactional
	public List<HrSalarylineDisplay> saveSalarayLine(List<HrSalarylineDisplay> masterList) {

		return modelService.saveDtlsWithId(hrSalarylineDisplayRepo, masterList);
	}

	@Transactional
	public List<HrSalaryBank> saveSalaryBank(List<HrSalaryBank> masterList) {

		return modelService.saveDtlsWithId(hrSalaryBankRepo, masterList);
	}

	@Transactional
	public List<HrJoblocation> saveJobLocation(List<HrJoblocation> masterList) {

		return modelService.saveDtls(hrJoblocationRepo, masterList);
	}

	@Transactional
	public List<HrJobcardOuttime> saveJobCardOutTime(List<HrJobcardOuttime> masterList) {

		return modelService.saveDtls(hrJobcardOuttimeRepo, masterList);
	}

	@Transactional
	public List<HrHourcountdtl> savehourCountDtl(List<HrHourcountdtl> masterList) {

		return modelService.saveDtls(hrHourcountdtlRepo, masterList);
	}

	@Transactional
	public HrCompanyDto saveCompany(HrCompanyDto data) {

		DateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss");
		String todayStr = dateFormat.format(Calendar.getInstance().getTime());
		data.SS_CREATOR = auth.getUserNo();
		data.SS_OG_NO = auth.getCompanyNo();
		data.SS_MODIFIER = auth.getUserNo();
		data.COMPANY_NO = auth.getCompanyNo();
		data.SS_CREATED_ON = todayStr;// new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

		data = dao.saveCompany(data);
		return data;
	}

	@Transactional
	public List<HrTransfer> saveTranfer(List<HrTransfer> masterList) {

		return modelService.saveDtls(hrTransferRepo, masterList);
		// return master;
	}

	@Transactional
	public List<BmPeriod> saveBmPeriod(List<BmPeriod> masterList) {

		return modelService.saveDtls(bmPeriodRepo, masterList);

	}

	@Transactional
	public List<HrOthourrange> saveOthourRange(List<HrOthourrange> masterList) {

		return modelService.saveDtls(othourrangeRepo, masterList);

	}

	@Transactional
	public HrDocFormat saveDocFormat(HrDocFormat master) {

		modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
		master = modelService.save(docFormatRepo, master);

		return master;

	}

	@Transactional
	public List<HrBasicFormulaSetup> saveBasicFormulaSetup(List<HrBasicFormulaSetup> masterList) {

		return modelService.saveDtls(basicFormulaSetupRepo, masterList);

	}

	@Transactional
	public List<HrWorkdaycntElement> saveWorkdaycntElement(List<HrWorkdaycntElement> masterList) {

		return modelService.saveDtls(workdaycntElementRepo, masterList);

	}

	public Object saveDefaultSetup(HrDefaultSetup data) {
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(hrDefaultSetupRepo, data);
		} else if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(hrDefaultSetupRepo, data);
		} else if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			hrDefaultSetupRepo.deleteById(data.pickNo());
		}
		return data;
	}

}
