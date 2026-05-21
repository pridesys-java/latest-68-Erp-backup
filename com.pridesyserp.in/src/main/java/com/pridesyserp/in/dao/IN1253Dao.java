/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import java.util.Map;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturn;
import com.pridesyserp.in.jpa.entity.InGatepassRcvreturndtl;

/**
 * @author Md. Meher Dewan on 10th August 2025
 */

public interface IN1253Dao extends BaseDao {

	String getInGatepassRcvReturnId();

	Map in1253RcvReturnPreInsert(InGatepassRcvreturn master);

	Map in1253RcvReturnPreUpdate(InGatepassRcvreturn master);

	Map in1253RcvReturnDtlPreInsert(InGatepassRcvreturn master, InGatepassRcvreturndtl dtl);

	Map in1253RcvReturnDtlPreUpdate(InGatepassRcvreturn master, InGatepassRcvreturndtl dtl);

	Map in1253RcvReturnDtlPreDelete(InGatepassRcvreturn master, InGatepassRcvreturndtl dtl);
}
