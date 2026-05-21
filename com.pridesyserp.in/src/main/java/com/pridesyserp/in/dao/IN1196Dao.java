/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InBillPayment;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1196Dao extends BaseDao {
    Map savePostVoucher(InBillPayment master);

}


