/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InReq;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1007Dao extends BaseDao {

  Map procApproved(InReq master);

  Map procrCreateForwardedReq(InReq master);
  
  Map procSubmitReqDao(Map<String, Object> data);
  
  Map procPostInsert(Map<String, Object> data);
  
  public boolean checkIfChildExist(Map<String, Object> data);
}