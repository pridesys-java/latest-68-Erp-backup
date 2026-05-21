/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao;

import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrBookingitem;

/**
 * @author Md. Meher Dewan on 13th April 2026
 */

public interface GR1359Dao extends BaseDao {
	void gr1359RcvRateUpdate(Map<String, Object> data);

	void gr1359BookingAccdtlDelete(GrBookingitem dtl);
}
