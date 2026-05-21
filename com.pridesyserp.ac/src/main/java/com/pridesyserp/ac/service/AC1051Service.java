/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.Bank;
import com.pridesyserp.ac.model.ChartCostCenter;
import com.pridesyserp.ac.model.Chart;
import com.pridesyserp.ac.model.ChartCompany;
import com.pridesyserp.ac.model.ConvEmployees;
import com.pridesyserp.ac.model.CostAllocationSetup;
import com.pridesyserp.ac.model.QJournalDtls;
import com.pridesyserp.ac.model.QJournalSetup;
import java.util.List;

import java.util.Map;

import org.springframework.stereotype.Service;
import java.util.Map;

/**
 *
 * @author pridesys
 */
public interface AC1051Service {
    
   
    List<QJournalDtls> saveQJournalDtls(QJournalSetup qJournalDtls);
    QJournalSetup saveQJournalSetup(QJournalSetup setup);


}
