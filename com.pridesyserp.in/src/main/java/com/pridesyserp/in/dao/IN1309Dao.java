/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import org.springframework.stereotype.Repository;
import com.pridesyserp.in.jpa.entity.InTrnQc;

/**
 * @author Md. Meher Dewan on 27 August 2025
 */

@Repository
public interface IN1309Dao extends BaseDao {
	String getReceiveBeforeQcId(InTrnQc master);
}
