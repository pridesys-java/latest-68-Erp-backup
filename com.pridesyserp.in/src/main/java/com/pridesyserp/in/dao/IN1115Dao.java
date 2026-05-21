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
 * @author LENOVO
 */
public interface IN1115Dao {

    Map procDirectApproval(InPurreq master);

    Map procBudgetLeadger(InPurreq master);

    Map procApproval(InPurreq master);
    
    Map purReqStatusUpdate(InPurreq master);
}
