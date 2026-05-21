/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1304Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.jpa.entity.HrTransfer;

import java.util.List;
import java.util.Map;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1304Dao extends BaseDao{
    public Map createLoanLimitCal(HR1304Dto data);
    public Map<String, Object> savePromotion(List<HrTransfer> dataList);
	public AppResponse calcMassPromotion(List<HrTransfer> data) throws Exception;
}
