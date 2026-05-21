package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.IN1281Service;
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
@RequestMapping(value = { "/in/in1281" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1281Controller extends BaseController {

	@Autowired
	IN1281Service in1281Service;

	@ApiOperation(value = "InPurcontractdtl", notes = "Accepts dynamic JSON data.")
	@ApiImplicitParams({ @ApiImplicitParam(required = true, dataType = "InPurcontractdtl", paramType = "body") })
	@RequestMapping("/save-current-lc-positioning-status")
	public AppResponse saveCurrentLcPositioningStatus(@RequestBody Map<String, Object> data) {
		return in1281Service.saveCurrentLcPositioningStatus(data);
	}

}
