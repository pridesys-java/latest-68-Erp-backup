/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher dewan
 */

@Service
public interface AC1061Service {
	Map<String, Object> saveAcBudgetAdjustMst(Map<String, Object> data);
}
