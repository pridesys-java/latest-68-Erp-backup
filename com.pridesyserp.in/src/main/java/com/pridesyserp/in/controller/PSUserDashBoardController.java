
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.dto.INDashBoard;
import com.pridesyserp.in.service.INDashBoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author rajuanul
 */
@RestController(value = "PSUserDashBoardController")
@RequestMapping(value = {"/in/psuserdashboard"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class PSUserDashBoardController extends BaseController{
    
    @Autowired
    INDashBoardService service;
    
    @RequestMapping("/proc-f-s1-ss1-today")
    public AppResponse procSs1Today(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.procSs1Today(data));
    }
    
    @RequestMapping("/proc-f-s1-ss2-outstanding")
    public AppResponse procS1Ss2Outstanding(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.procS1Ss2Outstanding(data));
    }
        
    @RequestMapping("/proc-f-s1-ss3-pur-req-status")
    public AppResponse procFS1Ss3PurreqStatus(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.procFS1Ss3PurreqStatus(data));
    }

    @RequestMapping("/proc-f-s1-ss4-wo-status")
    public AppResponse procFS1Ss4WoStatus(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.procFS1Ss4WoStatus(data));
    }

    @RequestMapping("/proc-s1-ss5-outstanding-dtl")
    public AppResponse procS1Ss5OutstandingDtl(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.procS1Ss5OutstandingDtl(data));
    }

    @RequestMapping("/proc-s1-ss6-today-dtl")
    public AppResponse procS1Ss6Todaydtl(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.procS1Ss6Todaydtl(data));
    }

    @RequestMapping("/proc-s1-ss4-wo-status-dtl")
    public AppResponse procS1Ss4WoStatusdtl(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.procS1Ss4WoStatusdtl(data));
    }

    @RequestMapping("/proc-s1-ss3-pur-req-status-dtl")
    public AppResponse procS1Ss3PurReqStatusdtl(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.procS1Ss3PurReqStatusdtl(data));
    }
   
}
