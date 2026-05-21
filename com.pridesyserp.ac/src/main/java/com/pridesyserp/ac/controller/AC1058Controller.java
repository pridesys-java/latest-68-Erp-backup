package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcBudgettransfer;
import com.pridesyserp.ac.service.AC1058Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Md. Meher Dewan
 */

@RestController(value = "AC1058Controller")
@RequestMapping(value = { "/ac/ac1058" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class AC1058Controller extends BaseController {

	@Autowired
	AC1058Service ac1058Service;

	@RequestMapping("/save-budgettransfer")
	public AppResponse saveParticular(@RequestBody List<AcBudgettransfer> dataList) {
		return AppResponse.build(HttpStatus.OK).body(ac1058Service.saveBudgettransfer(dataList));
	}
	
	@RequestMapping("/delete-budgettransfer")
	public AppResponse deleteParticular(@RequestParam("BUDGETTRANS_NO") Long id) {
		return AppResponse.build(HttpStatus.OK).body(ac1058Service.deleteBudgettransfer(id));
	}

}
