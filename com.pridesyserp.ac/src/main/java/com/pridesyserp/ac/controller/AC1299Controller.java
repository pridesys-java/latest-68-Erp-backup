package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcEftpayment;
import com.pridesyserp.ac.service.AC1299Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Ac1299Controller")
@RequestMapping(value = { "/ac/ac1299" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class AC1299Controller extends BaseController {

	@Autowired
	AC1299Service ac1299Service;

	@RequestMapping("/save-payment-advice")
	public AppResponse savePamentAdvice(@RequestBody Map<String, Object> request) {
		return AppResponse.build(HttpStatus.OK).body(ac1299Service.savePaymentAdvice(request));
	}

	@RequestMapping("/delete-payment-advice")
	public AppResponse deletePamentAdvice(@RequestParam("EFTPAYMENT_NO") Long eftPaymentNo) {
		return AppResponse.build(HttpStatus.OK).body(ac1299Service.deletePaymentAdvice(eftPaymentNo));
	}

	@RequestMapping("/delete-payment-advice-dtl")
	public AppResponse deletePamentAdviceDtl(@RequestParam("EFTPAYMENTDTL_NO") Long eftPaymentDtlNo) {
		return AppResponse.build(HttpStatus.OK).body(ac1299Service.deletePaymentAdvice(eftPaymentDtlNo));
	}

}
