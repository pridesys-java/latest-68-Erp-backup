/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1202Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionTran;
import com.pridesyserp.hr.jpa.entity.HrPensionTranLoanInfo;
import java.util.Map;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1202Dao extends BaseDao{
    
    public boolean deleteByData(HrPensionTran data);
    public boolean deleteByDtlData(HrPensionTranLoanInfo data);
    public Map submit (HR1202Dto data);
    public Map pensionPayment (HR1202Dto data);
    
    
}
