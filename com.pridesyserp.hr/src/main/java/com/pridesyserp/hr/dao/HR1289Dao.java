/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1289Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import java.util.Map;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1289Dao extends BaseDao{
    
    public boolean deleteByData(HrIncrement data);
    public Map createIncrementProcess(HR1289Dto data);
    public Map multiDeleteincrement(HR1289Dto data);
    public Map Deleteincrement(HR1289Dto data);
    
}
