package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.service.IN1026Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author rajuan
 */
@RestController(value = "In1026Controller")
@RequestMapping(value = { "/in/in1026" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1026Controller extends BaseController {

	@Autowired
	IN1026Service service;

	@RequestMapping("/save-purchase-return")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

	@RequestMapping("/delete-purchase-return")
	public AppResponse deleteMaster(@RequestBody InTrn data) {
		service.deleteMaster(data);
		return AppResponse.build(HttpStatus.OK);
	}

	@RequestMapping("/remove-item-srl")
	public AppResponse deleteItemSrl(@RequestBody InItemsrl data) {
		service.deleteItemSrl(data);
		return AppResponse.build(HttpStatus.OK);
	}

	@RequestMapping("/pr-source-stock-qty-chk")
	public AppResponse prSourceStockQtyChk(@RequestBody List<InTrndtl> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.prSourceStockQtyChk(dataList));
	}

}
