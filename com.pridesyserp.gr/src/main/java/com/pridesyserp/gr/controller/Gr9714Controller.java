package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR2702Service;
import com.pridesyserp.gr.service.GR9714Service;

import java.sql.Connection;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Md. Meher Dewan
 */
@RestController
@RequestMapping(value = { "/gr/gr9714" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr9714Controller extends BaseController {

	@Autowired
	private GR9714Service gr9714Service;

	@RequestMapping(value = "/sewing-production")
	public AppResponse getSewingProduction(@RequestBody Map<String, Object> params) throws Exception {

		return AppResponse.build(HttpStatus.OK).body(gr9714Service.getSewingProduction(params));

	}

}
