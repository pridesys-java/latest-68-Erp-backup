/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.jpa.entity.SlCustomer;
import com.pridesyserp.sl.jpa.entity.SlCusttype;

/**
 *
 * @author LENOVO
 */
public interface SL1045Dao extends BaseDao {

    void procPostCustType(SlCusttype master);

    void procPostUpdtType(SlCusttype master);

    void procPostInsert(SlCustomer master);

    void procPostupdate(SlCustomer master);
}
