package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrOrderfabCost;
import com.pridesyserp.kn.service.KN1002Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.kn.jpa.entity.GrOrderfabsizedia;
import com.pridesyserp.kn.jpa.entity.GrOrderfabyarn;
import com.pridesyserp.kn.jpa.entity.GrOrderfabService;
import com.pridesyserp.kn.jpa.entity.GrOrderfabyarnstripe;

@RestController
@RequestMapping(value = { "/kn/kn1002" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1002Controller extends BaseController {

	@Autowired
	KN1002Service service;

	@RequestMapping("/gr-orderfabsizedia-list")
	public AppResponse grOrderfabsizediaList(@RequestBody List<GrOrderfabsizedia> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderfabsizediaList(data));
	}

	@RequestMapping("/gr-orderfabyarn-list")
	public AppResponse grOrderfabyarnList(@RequestBody List<GrOrderfabyarn> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderfabyarnList(data));
	}

	@RequestMapping("/gr-orderfab-service-list")
	public AppResponse grOrderfabServiceList(@RequestBody List<GrOrderfabService> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderfabServiceList(data));
	}

	@RequestMapping("/gr-orderfab-list")
	public AppResponse grOrderfabList(@RequestBody List<Map<String, Object>> data) {
		return service.grOrderfabList(data);
	}

	@RequestMapping("/gr-orderfabyarnstripe-list")
	public AppResponse grOrderfabyarnstripeList(@RequestBody List<GrOrderfabyarnstripe> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderfabyarnstripeList(data));
	}

	@RequestMapping("/gr-orderfab-cost-list")
	public AppResponse grOrderfabCostList(@RequestBody List<GrOrderfabCost> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderfabCostList(data));
	}

	@RequestMapping("/gr-orderfab-consume-cost-list")
	public AppResponse grOrderfabConsumeCostList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderfabConsumeCostList(data));
	}


}
