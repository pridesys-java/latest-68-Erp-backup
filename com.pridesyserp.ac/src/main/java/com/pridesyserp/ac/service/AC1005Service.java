/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.GroupPeriod;
import com.pridesyserp.ac.model.Period;

/**
 *
 * @author pridesys
 */
public interface AC1005Service {

    Period savePeriod(Period period);

   GroupPeriod saveGroupPeriod(GroupPeriod groupPeriod);

    
}
