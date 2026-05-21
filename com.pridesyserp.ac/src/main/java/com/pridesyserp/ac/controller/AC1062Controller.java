package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.service.AC1062Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1062Controller")
@RequestMapping(value = { "/ac/ac1062" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class AC1062Controller extends BaseController {

	private AC1062Service service;
	private AuthService authService;

	@Autowired
	public AC1062Controller(AC1062Service _service, AuthService authService) {
		this.service = _service;
		this.authService = authService;

	}

	@RequestMapping("/save-voucher")
	public AppResponse saveVoucher(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveVoucher(data));
	}

	@RequestMapping("/remove-dtl-single")
	public AppResponse removeVoucherDtlSingle(@RequestParam("VDTL_NO") Long vdtlNo) {
		return AppResponse.build(HttpStatus.OK).body(service.removeVoucherDtlSingle(vdtlNo));
	}

}
