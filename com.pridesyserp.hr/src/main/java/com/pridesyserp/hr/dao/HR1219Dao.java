/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrPensionBank;
import com.pridesyserp.hr.jpa.entity.HrPensionBankBranch;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1219Dao extends BaseDao{
   public boolean deleteByData(HrPensionBank data); 
   public boolean deleteByDtlData(HrPensionBankBranch data);
}
