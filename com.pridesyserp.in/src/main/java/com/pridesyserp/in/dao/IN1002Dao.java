/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1002Dao extends BaseDao {

    Map procApproval(InPurreq master);
    boolean checkIfChildExist(Map<String, Object> data);
    Map procPostInsert(Map<String, Object> data);
    Map procSubmitPurReq(Map<String, Object> data);
	Map<String, Object> getInLastPurchaseList(Map<String, Object> data);
	Map in1002PurreqPreInsert(InPurreq master);
	InPurreqdtl purreqdtlPreInsert(InPurreq master, InPurreqdtl dtl);
	InPurreqdtl purreqdtlPreUpdate(InPurreq master, InPurreqdtl dtl, Map param);
	Map in1002PurreqPreUpdate(InPurreq master);
}
