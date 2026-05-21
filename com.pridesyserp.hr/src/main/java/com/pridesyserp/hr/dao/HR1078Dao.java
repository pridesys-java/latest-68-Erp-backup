/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrTransfer;
import java.sql.Date;
import java.util.Map;

/**
 *
 *  HR_1078 Promotion
 */
public interface HR1078Dao extends BaseDao {

    Map getBasicGross(Long empNo, Date transferDate, Double oldBasic, Double basic);
    Map processIncrRecord(HrTransfer data);
    HrTransfer  processPromotion(HrTransfer  data);
    HrTransfer processDelete(HrTransfer data);
    HrTransfer saveTransfer(HrTransfer  master);

}

