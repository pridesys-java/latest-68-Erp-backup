/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.dao;
import com.pridesyserp.sa.jpa.entity.SaLookup;
import com.pridesyserp.sa.jpa.entity.SaLookupdtl;

public interface SA1010Dao extends BaseDao {
    
    boolean deleteByData(SaLookup data);
    boolean deleteByDtlData(SaLookupdtl data);
    boolean saveSaLookupdtl(SaLookupdtl data);
    boolean updateSaLookupdtl(SaLookupdtl data);
    
}
