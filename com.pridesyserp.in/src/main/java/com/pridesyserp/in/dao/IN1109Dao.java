/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InLoanorder;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1109Dao extends BaseDao {

    Map procCreateAmentment(Long loNo);

    Map getPrice(InLoanorder master);
    
    String getLoId(InLoanorder master);
    
}
