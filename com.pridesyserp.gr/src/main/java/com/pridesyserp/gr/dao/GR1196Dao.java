/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao;

import com.pridesyserp.gr.dto.BillPaymentDto;
import com.pridesyserp.gr.dto.BillPaymentDtlDto;
import com.pridesyserp.gr.dto.BillPaymentdistDto;
import java.util.List;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface GR1196Dao extends BaseDao {

    public List<Map<String, Object>> getCompanies(Map<String, Object> params);

    public List<Map<String, Object>> getAccountHolders(Map<String, Object> params);

    public Map<String, Object> copyCapacityMonth(Map<String, Object> params);

    public List<Map<String, Object>> capacitiesByMonth(Map<String, Object> params);

    public List<Map<String, Object>> getCapacity(Map<String, Object> params);

    public Map<String,Object> addCapacityMonth(Map<String, Object> params);

    public Map<String,Object> updateCapacityMonth(Map<String, Object> params);

    public int removeCapacityMonth(Map<String, Object> params);

    public List<Map<String, Object>> capacityAllocationsByMonth(Map<String, Object> params);

    public Map<String, Object> getCapacityAllocation(Map<String, Object> params);

    public Map<String,Object> addCapacityAllocation(Map<String, Object> params);

    public Map<String,Object> updateCapacityAllocation(Map<String, Object> params);

    public int removeCapacityAllocation(Map<String, Object> params);

    public Map<String, Object> planFloorDtlInsert(Map<String, Object> params);

    public Map<String, Object> planFloorDtlUpdate(Map<String, Object> params);

    public int planFloorDtlDelete(Map<String, Object> params);

}
