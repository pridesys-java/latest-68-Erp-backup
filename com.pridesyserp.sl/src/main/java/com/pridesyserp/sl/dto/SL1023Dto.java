/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dto;

import java.util.List;
import com.pridesyserp.sl.jpa.entity.SlNegofundsetup;
import com.pridesyserp.sl.jpa.entity.SlRealizationsetup;

import javax.persistence.Transient;

import com.pridesyserp.core.model.Model;

/**
 *
 * @author Md. Meher Dewan
 */
public class SL1023Dto extends Model {

	public Long BANKDTL_NO;

	public Long BANK_NO;

	public Long ACC_NO;

	public String BANK_ACC_NO;

	public String BANK_ACC_TYPE;

	public Long BANK_OPEN_BALANCE;

	public Long SALES_ACC_NO;

	public Long CHECK_BOOK;

	public Long LC_ADVISING;

	public Long SHORT_REAL_ACC_NO;

	public Long ACCESS_REAL_ACC_NO;

	public Long EXPORT_GROUP_COST_NO;

	public Long IMPORT_GROUP_COST_NO;

	public Long AC_COMPANY_NO;
	
	@Transient
	public List<SlNegofundsetup> negofundsetup;

	@Transient
	public List<SlRealizationsetup> realizationsetup;

}
