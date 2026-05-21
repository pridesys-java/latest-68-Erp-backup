/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategory;
import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategoryEle;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1212Dao extends BaseDao{
    
   public boolean deleteByData(HrPenPayrollCategory data); 
   public boolean deleteByDtlData(HrPenPayrollCategoryEle data);
    
}
