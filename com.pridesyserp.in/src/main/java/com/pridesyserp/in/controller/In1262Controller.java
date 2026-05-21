package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.IN1262Service;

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
@RequestMapping(value = { "/in/in1262" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1262Controller extends BaseController {

	@Autowired
	IN1262Service in1262Service;

	@ApiOperation(value = "Save In Gatepass Receive Return", notes = "Accepts dynamic JSON data.")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "body", value = "Gate pass data", required = true, dataType = "InGatepassRcvreturn", paramType = "body") })
	@RequestMapping("/save-gate-pass-receive-return")
	public AppResponse saveGatepassReceiveReturn(@RequestBody Map<String, Object> data) {
		return in1262Service.saveGatepassReceiveReturn(data);
	}

}
