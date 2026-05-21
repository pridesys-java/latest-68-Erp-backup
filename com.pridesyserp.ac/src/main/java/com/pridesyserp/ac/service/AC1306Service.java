/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import org.springframework.stereotype.Service;

import com.pridesyserp.ac.jpa.entity.AcMoneyadjustMstr;

/**
 *
 * @author Kawshik Banerjee
 */
@Service
public interface AC1306Service {
    AcMoneyadjustMstr saveAcMoneyadjustMstr(AcMoneyadjustMstr data);
    boolean deleteMoneyAdjustMstr(Long id);
}
