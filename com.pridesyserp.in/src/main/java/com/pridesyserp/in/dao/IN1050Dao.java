/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InBill;
import com.pridesyserp.in.jpa.entity.InBilldtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1050Dao extends BaseDao {

    void procPostUpdate(Map<String, Object> master);

    Map savePostVoucher(InBill master);

    Map getData(InBilldtl master);

}
