/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao;

import java.util.Map;

import com.pridesyserp.sl.dto.SL1027PostUnpostValidaton;
import com.pridesyserp.sl.dto.SL1027PostVaoucher;

/**
 *
 * @author LENOVO
 */
public interface SL1027Dao extends BaseDao {

	Map generateSlPostVoucher(SL1027PostVaoucher dto);

	Map postUnpostValidation(SL1027PostUnpostValidaton dto);
	
	void setVpd(Long pCompanyNo);
	
//	String genId(Map param);

}
