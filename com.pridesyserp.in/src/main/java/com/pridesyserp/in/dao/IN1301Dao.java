/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InPurreq;
import java.util.Map;

/**
 *
 * @author ASIF AHMED (21-Mar-2022)
 */
public interface IN1301Dao extends BaseDao {

    Map returnSlipTransaction(Map<String, Object> data);

}
