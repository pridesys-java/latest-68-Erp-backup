/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.dao;
import com.pridesyserp.sa.jpa.entity.SaBmCalendar;
import com.pridesyserp.sa.jpa.entity.SaBmPeriod;


public interface SA1002Dao extends BaseDao {
    
    public boolean deleteByData(SaBmPeriod data);
    public boolean deleteByCalData(SaBmCalendar data);
    public boolean saveBmCalendar(SaBmCalendar data);
    public boolean updateBmCalendar(SaBmCalendar data);
    
}
