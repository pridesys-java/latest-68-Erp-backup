
package com.pridesyserp.fs.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.fs.service.FsCommonService;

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
 * @author Md. Meher Dewan on 16th March 2026
 */

@RestController
@RequestMapping(value = { "/fs/common" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class FsCommonController extends BaseController {

	@Autowired
	FsCommonService service;

	@RequestMapping("/item-stock-qty")
	public AppResponse itemStockQty(@RequestBody List<Map<String, Object>> request) {
		return AppResponse.build(HttpStatus.OK).body(service.itemStockQty(request));
	}

}
