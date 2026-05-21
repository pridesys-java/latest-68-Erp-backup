/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao;

import com.pridesyserp.gr.jpa.entity.GrSupinquiryitem;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryorder;

/**
 * @author Md. Meher Dewan on 7th April 2026
 */

public interface GR1382Dao extends BaseDao {
	void suppInqueryAccDelete(GrSupinquiryitem itemDtl);
	void suppInqueryOrderPreDelete(GrSupinquiryorder orderDtl);
}
