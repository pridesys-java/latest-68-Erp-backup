package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1303Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.dto.GrHrOrderdtlDto;
import com.pridesyserp.gr.jpa.entity.GrOrderWashprocess;
import com.pridesyserp.gr.jpa.entity.GrOrderWashprocessTp;
import com.pridesyserp.gr.jpa.entity.GrOrdercolor;
import com.pridesyserp.gr.jpa.entity.GrOrdercolorsize;
import com.pridesyserp.gr.jpa.entity.GrOrderprocesstemplate;
import com.pridesyserp.gr.jpa.entity.GrOrdersize;

@RestController
@RequestMapping(value = { "/gr/gr1303" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1303Controller extends BaseController {

	@Autowired
	GR1303Service service;

	@RequestMapping("/gr-order-single")
	public AppResponse grOrderSingle(@RequestBody Map<String, Object> params) {
		return AppResponse.build(HttpStatus.OK).body(service.update(params));
	}

	@RequestMapping("/gr-ordersize-list")
	public AppResponse grOrdersizeList(@RequestBody List<GrOrdersize> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrdersizeList(data));
	}

	@RequestMapping("/order-color-single")
	public AppResponse orderColorSingle(@RequestBody GrOrdercolor data) {
		return AppResponse.build(HttpStatus.OK).body(service.orderColorSingle(data));
	}

	@RequestMapping("/gr-order-washprocess-tp-single")
	public AppResponse grOrderWashprocessTpSingle(@RequestBody GrOrderWashprocessTp data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderWashprocessTpSingle(data));
	}

	@RequestMapping("/gr-orderprocesstemplate-single")
	public AppResponse grOrderprocesstemplateSingle(@RequestBody GrOrderprocesstemplate data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderprocesstemplateSingle(data));
	}

	@RequestMapping("/gr-ordercolor-list")
	public AppResponse grOrdercolorList(@RequestBody List<GrOrdercolor> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrdercolorList(data));
	}

	@RequestMapping("/gr-order-washprocess-list")
	public AppResponse grOrderWashprocessList(@RequestBody List<GrOrderWashprocess> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderWashprocessList(data));
	}

	@RequestMapping("/gr-order-colorsize-list")
	public AppResponse grOrderColorSizeList(@RequestBody List<GrOrdercolorsize> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderColorSizeList(data));
	}

	@RequestMapping("/gr-order-washsupplier-list")
	public AppResponse saveGrOrderWashsupplierList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrOrderWashsupplierList(data));
	}

	@RequestMapping("/save-gr-orderdtl")
	public AppResponse saveGrOrderdtl(@RequestBody Map<String, Object> request) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrOrderdtl(request));
	}

	@RequestMapping(value = "/save-gr-hm-orderdtl", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public AppResponse saveGrHmOrderdtl(@RequestBody GrHrOrderdtlDto dto) {
		return service.saveGrHmOrderdtl(dto);
	}

	@RequestMapping("/save-gr-order")
	public AppResponse saveGrOrder(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrOrder(data));
	}
	
	@RequestMapping(value = "/save-gr-hm-order-list", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public AppResponse saveGrHmOrderList(@RequestBody Map<String, Object> request) {
		return service.saveGrHmOrderList(request);
	}
	
}
