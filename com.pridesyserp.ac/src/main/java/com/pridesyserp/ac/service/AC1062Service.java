/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import java.util.Map;

/**
 * @author pridesys
 */

public interface AC1062Service {
	Map<String, Object> saveVoucher(Map<String, Object> data);

	boolean removeVoucherDtlSingle(Long vdtlNo);
}
