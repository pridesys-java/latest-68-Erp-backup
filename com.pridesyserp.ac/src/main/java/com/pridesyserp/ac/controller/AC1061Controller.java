package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcBudgetAdjustMst;
import com.pridesyserp.ac.service.AC1061Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

/**
 * @author Md. Meher dewan
 */

@RestController(value = "AC1061Controller")
@RequestMapping(value = { "/ac/ac1061" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class AC1061Controller extends BaseController {

	private final AC1061Service ac1061Service;
	private final AuthService authService;

	@RequestMapping("/save-budget-adjust-mst")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(ac1061Service.saveAcBudgetAdjustMst(data));
	}
}
