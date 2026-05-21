/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.CheckSetup;

import java.util.Map;

/**
 *
 * @author pridesys
 */
public interface AC1022Dao {

    Map createChequeSetup(String CheckBookIid, String bankAccNo, String CheckCount,
            String FirstCheckNo, Long VtypeNo, Long Status, Long EmpNo, String alis, Long CompanyNo);

    Map removeChequeSetup(String bankAccNo, String ChecqueBookId);

    CheckSetup saveCheckSetups(CheckSetup checkSetup);

    String generateChkBookId(CheckSetup master);
}
