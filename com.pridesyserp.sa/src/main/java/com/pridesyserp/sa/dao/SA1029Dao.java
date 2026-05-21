/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.dao;

import com.pridesyserp.sa.jpa.entity.SaWithHoldingTax;
import com.pridesyserp.sa.jpa.entity.SaWithHoldingTaxSlab;

/**
 *
 * @author masum
 */
public interface SA1029Dao extends BaseDao{
    
    boolean deleteByData(SaWithHoldingTax data);
    boolean deleteByDtlData(SaWithHoldingTaxSlab data);
    boolean saveSaWithHoldingTaxSlab(SaWithHoldingTaxSlab data);
    boolean updateSaWithHoldingTaxSlab(SaWithHoldingTaxSlab data);
    
}
