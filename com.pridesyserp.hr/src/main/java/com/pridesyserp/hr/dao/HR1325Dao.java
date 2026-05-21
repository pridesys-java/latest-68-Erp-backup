/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1325Dto;
import com.pridesyserp.hr.jpa.entity.HrFuelBill;
import com.pridesyserp.hr.jpa.entity.HrFuelBillMst;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1325Dao extends BaseDao{
    public boolean deleteByData(HrFuelBillMst data);
    public boolean deleteByDtlData(HrFuelBill data);
    public Map createFuelBillMst(HR1325Dto data);
    public Map deleteFuelBillMst(HR1325Dto data);
    public Map GetEmpInfo(HashMap<String,Object> param);
    public Map fetchData(HashMap<String,Object> param);
}
