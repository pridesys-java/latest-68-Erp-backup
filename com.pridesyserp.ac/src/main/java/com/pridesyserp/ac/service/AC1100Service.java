package com.pridesyserp.ac.service;

import com.pridesyserp.ac.jpa.entity.AcProcesscost;

import java.util.Map;

/**
 * @author Md. Meher Dewan
 */

public interface AC1100Service {
    Map<String, Object> saveProcessCost(Map<String, Object> request);
    boolean deleteProcessCost(Long id);
    boolean deleteProcessCostDtl(Long dtlId);
}
