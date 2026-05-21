/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1215Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionPayroll;
import com.pridesyserp.hr.jpa.entity.HrPensionPayrollDtl;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1215Dao extends BaseDao{
    
   public boolean deleteByData(HrPensionPayroll data); 
   public boolean deleteByDtlData(HrPensionPayrollDtl data);
   public HR1215Dto createPensionPayroll(HR1215Dto data);
   public HR1215Dto modifyPensionPayrollMultiple(HR1215Dto data);
   
    
}
