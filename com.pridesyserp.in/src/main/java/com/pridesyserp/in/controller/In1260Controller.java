package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.IN1260Service;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/in/in1260" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1260Controller extends BaseController {

	@Autowired
	IN1260Service in1260Service;

	@ApiOperation(value = "Save Gate Pass", notes = "Accepts dynamic JSON data.")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "body", value = "Gate pass data", required = true, dataType = "InGengatepass", paramType = "body") })
	@RequestMapping("/save-in-gen-gate-pass")
	public AppResponse saveInGengatepass(@RequestBody Map<String, Object> data) {
		return in1260Service.saveInGengatepass(data);
	}

}
