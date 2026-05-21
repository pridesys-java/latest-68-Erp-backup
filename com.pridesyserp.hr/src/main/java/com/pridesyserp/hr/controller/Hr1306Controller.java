package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1306Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.jpa.entity.HrTransferReq;

@RestController
@RequestMapping(value = { "/hr/hr1306" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1306Controller extends BaseController {

	@Autowired
	HR1306Service hr1306Service;

	@RequestMapping("/save-hr-transfer")
	public AppResponse saveHrTransfer(@RequestBody Map<String, Object> request) {
		return AppResponse.build(HttpStatus.OK).body(hr1306Service.saveHrTransfer(request)).message("Success");
	}

	@RequestMapping("/save-hr-transfer-mass")
	public AppResponse saveHrTransferMass(@RequestBody List<Map<String, Object>> request) {
		return hr1306Service.saveHrTransferMass(request);
	}

	@RequestMapping("/save-hr-transfer-list")
	public AppResponse saveHrTransferList(@RequestBody List<Map<String, Object>> request) {
		return AppResponse.build(HttpStatus.OK).body(hr1306Service.saveHrTransferList(request)).message("Success");
	}
	
}
