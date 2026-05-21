package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.service.KN1402Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.kn.jpa.entity.KnDemand;
import com.pridesyserp.kn.jpa.entity.KnDemandQainfoTemp;
import com.pridesyserp.kn.jpa.entity.KnDemandfabdtl;
import com.pridesyserp.kn.jpa.entity.KnDemandorder;

@RestController
@RequestMapping(value = { "/kn/kn1402" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1402Controller extends BaseController {

	@Autowired
	KN1402Service service;

	@RequestMapping("/kn-demand-single")
	public AppResponse knDemandSingle(@RequestBody KnDemand data) {
		return AppResponse.build(HttpStatus.OK).body(service.knDemandSingle(data));
	}

	@RequestMapping("/kn-demand-qainfo-temp-single")
	public AppResponse Save(@RequestBody KnDemandQainfoTemp data) {
		return AppResponse.build(HttpStatus.OK).body(service.Save(data));
	}

	@RequestMapping("/kn-demandorder-list")
	public AppResponse knDemandorderList(@RequestBody List<KnDemandorder> data) {
		return AppResponse.build(HttpStatus.OK).body(service.knDemandorderList(data));
	}

	@RequestMapping("/kn-demandfabdtl-list")
	public AppResponse knDemandfabdtllList(@RequestBody List<KnDemandfabdtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.knDemandfabdtllList(data));
	}
}
