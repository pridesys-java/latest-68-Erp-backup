/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1004Dao;
import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.core.service.AuthService;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Jubayer
 */
@Service
public class AC1004Service {
	private AuthService authService;
	private AC1004Dao dao;

	@Autowired
	public AC1004Service(AuthService authService, AC1004Dao dao) {
		this.dao = dao;
		this.authService = authService;
	}

	@Transactional
	public Voucher saveVoucher(Voucher voucher) {
		Long sqlState = voucher.SQL_STATE;

		voucher.SS_CREATOR = authService.getUserNo();
		voucher.SS_OG_NO = authService.getCompanyNo();
		voucher.COMPANY_NO = authService.getCompanyNo();
		voucher.CHECK_BY = authService.getUserNo();
		voucher.POST_BY = authService.getUserNo();
		voucher.SS_MODIFIER = authService.getUserNo();

		Map vDtl = dao.saveVoucherDtl(dao.saveVoucher(voucher));
		Double dr = 0d;
		Double cr = 0d;

		if (vDtl != null) {
			voucher = (Voucher) vDtl.get("voucher");
			dr = Double.parseDouble(vDtl.get("comulativeDr").toString());
			cr = Double.parseDouble(vDtl.get("comulativeCr").toString());
		}
		if (sqlState == 1 && vDtl != null) {
			dao.processVoucherMailGenerate(voucher, dr, cr);
		} else if (voucher.VOUCHER_DTL_CHANGE_FLAG == 1 && vDtl != null) {
			dao.processVoucherMailGenerate(voucher, dr, cr);
		}

		return voucher;
	}

}
