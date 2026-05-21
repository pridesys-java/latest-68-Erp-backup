/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao;

import java.util.Map;

import com.pridesyserp.gr.jpa.entity.GrBookingitem;

/**
 * @author Md. Meher Dewan on 31st March 2026
 */

public interface GR1311Dao extends BaseDao {

	void gr1311RcvRateUpdate(Map<String, Object> data);

	void gr1311BookingAccdtlDelete(GrBookingitem itemDtl);

}
