/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1290Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionIncrement;
import com.pridesyserp.hr.jpa.entity.HrPensionIncrementSch;
import java.util.Map;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface HR1290Dao extends BaseDao {
    
    public HR1290Dto update(HR1290Dto data);
    public HrPensionIncrementSch updateHrPensionIncrementSch(HrPensionIncrementSch data);
    public boolean deleteHrPensionIncrement(HrPensionIncrement data);
    public Map pensionIncrementDel(HR1290Dto data);
    public Map pensionIncrementProcess(HR1290Dto data);
    
}
