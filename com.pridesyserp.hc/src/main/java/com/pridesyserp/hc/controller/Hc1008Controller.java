package com.pridesyserp.hc.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hc.service.Hc1008Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/hc/hc1008" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hc1008Controller extends BaseController {

	@Autowired
	Hc1008Service service;

	@RequestMapping("/save-hc-sticker-mstdtl")
	public AppResponse saveHcStickerMstAndDtl(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcStickerMstAndDtl(data));
	}
}
