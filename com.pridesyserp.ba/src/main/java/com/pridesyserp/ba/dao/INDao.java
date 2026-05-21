/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ba.dao;

import java.util.List;

/**
 *
 * @author AZIZ
 */
public interface INDao extends BaseDao{
    List getStoreWiseValuation(String startDate, String endDate); 
    List getItemWiseValuation(String startDate, String endDate); 
    List getTopProduct(String startDate, String endDate,Long compnayNo); 
    List getTopSupplier(String startDate, String endDate,Long compnayNo); 
    
    
}
