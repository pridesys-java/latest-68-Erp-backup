/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InPurreq;

import java.sql.Date;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1216Dao extends BaseDao {

    Map procApproval(InPurreq master);
    boolean checkIfChildExist(Map<String, Object> data);
    Map procPostInsert(Map<String, Object> data);
    Map procSubmitPurReq(Map<String, Object> data);
    String getPkId(String prefix, Date date);
}
