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
public interface IN1003Dao extends BaseDao {

    Map saveDirectApproval(InPurreq master);

    Map saveStatusUpdate(InPurreq master);
    
    Map procGetPurStatus(InPurreq master);
}
