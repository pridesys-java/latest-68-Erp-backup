/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrAttendanceLockDtl;
import com.pridesyserp.hr.jpa.entity.HrAttendanceLockMst;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1166Dao extends BaseDao{
    
    public boolean deleteByData(HrAttendanceLockMst data);
    public boolean deleteByDtlData(HrAttendanceLockDtl data);
    
}
