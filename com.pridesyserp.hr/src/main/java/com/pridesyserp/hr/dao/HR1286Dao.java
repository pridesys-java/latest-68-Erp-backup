/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1286Dto;
import java.util.Map;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1286Dao extends BaseDao{
    public Map createBillPayment(HR1286Dto data);
}
