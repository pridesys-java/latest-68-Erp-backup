package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.service.AC1126Service;
import com.pridesyserp.core.model.AppResponse;
import lombok.RequiredArgsConstructor;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/ac/ac1126" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })

@RequiredArgsConstructor
public class AC1126Controller extends BaseController {

	private final AC1126Service ac1126Service;

	@RequestMapping("/save-voucher")
	public AppResponse savePamentAdvice(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(ac1126Service.saveVoucher(data));
	}

	@RequestMapping("/delete-voucher")
	public AppResponse deletePamentAdvice(@RequestParam("V_NO") Long voucherNo) {
		return AppResponse.build(HttpStatus.OK).body(ac1126Service.deleteVoucher(voucherNo));
	}

	@RequestMapping("/delete-voucher-dtl")
	public AppResponse deletePamentAdviceDtl(@RequestParam("VDTL_NO") Long voucherDtlNo) {
		return AppResponse.build(HttpStatus.OK).body(ac1126Service.deleteVoucherDtl(voucherDtlNo));
	}

}
