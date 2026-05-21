package com.pridesyserp.hr.common;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "hrCommonController")
@RequestMapping(value = {"/hr/common"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class HrCommonController {

    @Autowired
    HrCommonRepo commonRepo;
    @Autowired
    AuthService authService;

    @RequestMapping("/get-hr-types")
    public AppResponse getHrTypes(@RequestHeader(value = KEY.TOKEN) String token) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getHrTypes(authService.getUserNo(), authService.getCompanyNo()));
    }

    @RequestMapping("/get-companies")
    public AppResponse getCompanies() {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getCompanies(authService.getUserNo()));
    }

    @RequestMapping("/get-business-units")
    public AppResponse getBusinessUnits(@RequestHeader(value = KEY.TOKEN) String token) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getBusinessUnits());
    }

    @RequestMapping("/get-elements")
    public AppResponse getElements(@RequestHeader(value = KEY.TOKEN) String token) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getElements());
    }

    @RequestMapping("/get-f-s-types")
    public AppResponse getFSTypes(@RequestHeader(value = KEY.TOKEN) String token) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getFSTypes());
    }

    @RequestMapping("/get-job-locations")
    public AppResponse getJobLocations(@RequestHeader(value = KEY.TOKEN) String token) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getJobLocations());
    }

    @RequestMapping("/get-job-titles")
    public AppResponse getJobTitles(@RequestHeader(value = KEY.TOKEN) String token) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getJobTitles());
    }

    @RequestMapping("/get-job-types")
    public AppResponse getJobTypes(@RequestHeader(value = KEY.TOKEN) String token) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getJobTypes());
    }

    @RequestMapping("/get-employee-types")
    public AppResponse getEmployeeTypes(@RequestHeader(value = KEY.TOKEN) String token) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getEmployeeType());
    }

    @RequestMapping("/get-all-employees-short")
    public AppResponse getAllEmployeesShort(
            @RequestHeader(value = KEY.TOKEN) String token,
            @RequestParam(name = KEY.ACTIVE_STATE, required = false) Byte activeState) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getAllEmployeesShort(activeState));
    }

    @RequestMapping("/get-all-lines")
    public AppResponse getAllLines(
            @RequestHeader(value = KEY.TOKEN) String token,
            @RequestParam(name = KEY.COMPANY_NO, required = false) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(commonRepo.getAllLines(companyNo));
    }
}
