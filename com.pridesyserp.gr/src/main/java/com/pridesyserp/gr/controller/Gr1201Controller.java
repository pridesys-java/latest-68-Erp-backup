package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1201Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrBudgetcommissiondtl;
import com.pridesyserp.gr.jpa.entity.GrOrderbudget;
import com.pridesyserp.gr.jpa.entity.GrCmCosting;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetCost;

@RestController
@RequestMapping(value = { "/gr/gr1201" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1201Controller extends BaseController {

	@Autowired
	GR1201Service service;

	@RequestMapping("/gr-budgetcommissiondtl-list")
	public AppResponse grBudgetcommissiondtlList(@RequestBody List<GrBudgetcommissiondtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBudgetcommissiondtlList(data));
	}

	@RequestMapping("/gr-orderbudget-single")
	public AppResponse grOrderbudgetSingle(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetSingle(data));
	}

	@RequestMapping("/gr-cm-costing-single")
	public AppResponse grCmCostingSingle(@RequestBody GrCmCosting data) {
		return AppResponse.build(HttpStatus.OK).body(service.grCmCostingSingle(data));
	}

	@RequestMapping("/gr-orderbudget-cist-list")
	public AppResponse grOrderbudgetCistList(@RequestBody List<GrOrderbudgetCost> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetCistList(data));
	}

	@RequestMapping("/gr-orderbudget-cost-list")
	public AppResponse grOrderbudgetCostList(@RequestBody List<GrOrderbudgetCost> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetCostList(data));
	}

	@RequestMapping("/gr-orderbudgetadjust-list")
	public AppResponse grorderbudgetadjustList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grorderbudgetadjustList(data));
	}

	// #API_SECTION#

}
