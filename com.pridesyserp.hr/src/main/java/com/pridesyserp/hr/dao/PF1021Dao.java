/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.PfOpeningDtl;
import com.pridesyserp.hr.jpa.entity.PfOpeningMst;
import java.util.Map;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public interface PF1021Dao extends BaseDao{
    public boolean deleteByData(PfOpeningMst data);
    public boolean deleteByDtlData(PfOpeningDtl data);
    public Map processData(PfOpeningMst data);
    public Map processCheck(PfOpeningMst data);
    
}
