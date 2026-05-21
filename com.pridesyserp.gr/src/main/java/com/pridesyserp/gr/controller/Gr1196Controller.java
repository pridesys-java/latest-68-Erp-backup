package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1196Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrLocalAgent;

import java.util.List;
import java.util.Map;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/gr/gr1196"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1196Controller extends BaseController {

    @Autowired
    GR1196Service service;

    @RequestMapping("/company-list")
    public AppResponse getCompanies(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.getCompanies(data));
    }

    @RequestMapping("/account-holders")
    public AppResponse getAccountHolders(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.getAccountHolders(data));
    }

    @RequestMapping("/copy-month")
    public AppResponse copyCapacityMonth(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.copyCapacityMonth(data));
    }

    @RequestMapping("/capacities-by-month")
    public AppResponse capacitiesByMonth(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.capacitiesByMonth(data));
    }

    @RequestMapping("/get-capacitiy")
    public AppResponse getCapacity(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.getCapacity(data));
    }

    @RequestMapping("/add-capacitiy-month")
    public AppResponse addCapacityMonth(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.addCapacityMonth(data));
    }

    @RequestMapping("/update-capacitiy-month")
    public AppResponse updateCapacityMonth(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.updateCapacityMonth(data));
    }

    @RequestMapping("/remove-capacitiy-month")
    public AppResponse removeCapacityMonth(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.removeCapacityMonth(data));
    }

    @RequestMapping("/get-capacitiy-allocation")
    public AppResponse getCapacityAllocation(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.getCapacityAllocation(data));
    }

    @RequestMapping("/add-capacitiy-allocation")
    public AppResponse addCapacityAllocation(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.addCapacityAllocation(data));
    }

    @RequestMapping("/update-capacitiy-allocation")
    public AppResponse updateCapacityAllocation(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.updateCapacityAllocation(data));
    }

    @RequestMapping("/remove-capacitiy-allocation")
    public AppResponse removeCapacityAllocation(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.removeCapacityAllocation(data));
    }

    @RequestMapping("/plan-floor-dtl-insert")
    public AppResponse planFloorDtlInsert(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.planFloorDtlInsert(data));
    }

    @RequestMapping("/plan-floor-dtl-update")
    public AppResponse planFloorDtlUpdate(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.planFloorDtlUpdate(data));
    }

    @RequestMapping("/plan-floor-dtl-delete")
    public AppResponse planFloorDtlDelete(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.planFloorDtlDelete(data));
    }
    
    @RequestMapping("/gr-capacityplan")
    public AppResponse saveCapacityPlan(@RequestBody List<Map<String,Object>> request) throws Exception {
        return service.saveCapacityPlan(request);
    }
    
    @RequestMapping("/gr-capacityplandtl-list")
    public AppResponse saveCapacityPlandtlList(@RequestBody List<Map<String,Object>> request) throws Exception {
        return service.saveCapacityPlandtlList(request);
    }
    
    @RequestMapping("/gr-capacityplanfloordtl-list")
    public AppResponse saveCapacityPlanFloordtlList(@RequestBody List<Map<String,Object>> request) throws Exception {
        return service.saveCapacityPlanFloordtlList(request);
    }
    
    
}
