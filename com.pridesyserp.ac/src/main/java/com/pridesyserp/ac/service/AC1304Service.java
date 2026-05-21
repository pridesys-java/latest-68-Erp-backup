/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.jpa.entity.AcLccosttemplate;
import com.pridesyserp.ac.model.ChartCostCenter;
import com.pridesyserp.ac.model.Chart;
import com.pridesyserp.ac.model.ChartCompany;
import com.pridesyserp.ac.model.CostAllocationSetup;
import java.util.List;


/**
 *
 * @author pridesys
 */
public interface AC1304Service {
    AcLccosttemplate saveLccosttemplate(AcLccosttemplate data);
    boolean removeLccosttemplateSingle(Long lccosttemplateNo);
    boolean removeLccosttemplatedtlSingle(Long lccosttemplatedtlNo);
}
