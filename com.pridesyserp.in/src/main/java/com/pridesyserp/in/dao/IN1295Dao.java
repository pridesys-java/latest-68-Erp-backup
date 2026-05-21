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
 * @author ASIF AHMED (31-Jan-2022)
 */
public interface IN1295Dao extends BaseDao {

    Map procGetPurStatusUpdate(Map<String, Object> data);

}
