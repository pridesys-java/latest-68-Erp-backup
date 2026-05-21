/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.jpa.entity.SlCustomer;

/**
 *
 * @author LENOVO
 */
public interface SL1002Dao extends BaseDao {

    void procPostInsert(SlCustomer master);

    void procPostUpdate(SlCustomer master);

}
