/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR136Dto;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import java.sql.Date;
import java.util.Map;

/**
 *
 * HR_1129 Promotion(Mahmud)
 */
public interface HR1129Dao extends BaseDao {
HR136Dto saveTransfer(HR136Dto data);
void processDeleteTransfer(HrTransfer data);
Map getBasicGross(Long empNo, Date transferDate, Double oldBasic, Double basic);
HrTransfer processPromotionMass(HrTransfer data);
}
