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
import com.pridesyserp.hr.service.HR1096Service;

@RestController(value = "Hr1096Controller")
@RequestMapping(value = {"/hr/hr1096"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1096Controller extends BaseController {
	
	@Autowired
	HR1096Service service;
	
	@RequestMapping("/save-transport-stoppage")
	 public AppResponse save(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveTranportStoppage(dataList));
    }

}
