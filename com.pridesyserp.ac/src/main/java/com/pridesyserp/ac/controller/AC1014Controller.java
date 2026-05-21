/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1014Dao;
import com.pridesyserp.ac.model.BankReconciliation;
import com.pridesyserp.ac.service.AC1014Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "AC1014Controller")
@RequestMapping(value = { "/ac/ac1014" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class AC1014Controller extends BaseController {

	public static final String BANK_RECONCILIATION_ADD = "/save-bank-reconciliation";
	public static final String BANK_RECONCILED = "/bank-reconciled";

	private AC1014Dao dao;
	private AuthService authService;
	private AC1014Service service;

	@Autowired
	public AC1014Controller(AC1014Dao dao, AC1014Service service, AuthService authService) {
		this.dao = dao;
		this.service = service;
		this.authService = authService;
	}

	@RequestMapping(BANK_RECONCILIATION_ADD)
	public AppResponse updateBank(@RequestBody List<BankReconciliation> bankList) {
		return AppResponse.build(HttpStatus.OK).body(service.updateBank(bankList));
	}

	@RequestMapping(BANK_RECONCILED)
	public AppResponse bankReconciled(@RequestParam(value = KEY.REC_TYPE) String recType,
			@RequestParam(value = KEY.BANK_NO) Long bkNo,
//            @RequestParam(value = KEY.START_DATE) Date startDate,
//            @RequestParam(value = KEY.END_DATE) Date endDate,
			@RequestParam(value = KEY.START_DATE) java.util.Date startDate,
			@RequestParam(value = KEY.END_DATE) java.util.Date endDate) {

		Date sqlStartDate = new Date(startDate.getTime());
		Date sqlEndDate = new Date(endDate.getTime());

		return AppResponse.build(HttpStatus.OK).body(dao.bankReconciled(recType, bkNo, sqlStartDate, sqlEndDate));
	}

	@RequestMapping("/proc-balance-query")
	public AppResponse procBalanceQuery(@RequestParam(value = KEY.START_DATE) Date startDate,
			@RequestParam(value = KEY.END_DATE) Date endDate, @RequestParam(value = KEY.ACC_NO) Long accNo) {
		return AppResponse.build(HttpStatus.OK).body(dao.procBalanceQuery(startDate, endDate, accNo));
	}

}
