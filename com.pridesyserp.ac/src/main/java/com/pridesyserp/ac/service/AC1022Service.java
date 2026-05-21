/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.CheckSetup;
import java.util.List;

/**
 *
 * @author pridesys
 */
public interface AC1022Service {
    List<CheckSetup> saveCheckSetups(List<CheckSetup> checkSetups);
}
