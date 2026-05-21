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
 * @author ASIF AHMED (08-Mar-2022)
 */
public interface IN1302Dao extends BaseDao {

    Map procPurStatusUpdate(Map<String, Object> data);

}
