/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrLeavePayment;
import com.pridesyserp.hr.jpa.entity.HrLeavePaymentDtl;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1090Dao extends BaseDao{
   public HrLeavePayment processHrLeavePayment(HrLeavePayment data);
    
   public boolean deleteByData(HrLeavePayment data); 
//   public boolean deleteByDtlData(HrLeavePaymentDtl data);
    
}
