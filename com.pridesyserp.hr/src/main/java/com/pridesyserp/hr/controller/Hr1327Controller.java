package com.pridesyserp.hr.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrTrItemTrack;
import com.pridesyserp.hr.service.HR1327Service;


@RestController(value = "Hr1327Controller")
@RequestMapping(value = {"/hr/hr1327"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1327Controller extends BaseController {
	
	@Autowired
    HR1327Service service;
	

    @RequestMapping("/save-item-track")
    public AppResponse save(@RequestBody Map<String, Object> datalist) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItemTrack(datalist));
    }   

}
