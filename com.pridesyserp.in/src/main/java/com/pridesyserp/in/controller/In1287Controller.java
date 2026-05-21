package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.service.IN1287Service;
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

/**
 *
 * @author rajuanul
 */
@RestController(value = "In1287Controller")
@RequestMapping(value = { "/in/in1287" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1287Controller extends BaseController {

	@Autowired
	IN1287Service service;

	@RequestMapping("/save-internal-receive")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

	@RequestMapping("/save-location")
	public AppResponse saveorderTypeHead(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLocation(dataList));
	}

	@RequestMapping("/save-item-srl")
	public AppResponse saveItemSrl(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemSrl(dataList));
	}

	@RequestMapping("/remove-item-srl")
	public AppResponse deleteItemSrl(@RequestBody InItemsrl data) {
		service.deleteItemSrl(data);
		return AppResponse.build(HttpStatus.OK);
	}

	@RequestMapping("/remove-internal-receive")
	public AppResponse deleteByTrnNo(@RequestParam("TRN_NO") Long trnNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteByTrnNo(trnNo));
	}

	@RequestMapping("/remove-Internal-receive-dtl")
	public AppResponse deleteByTrndNo(@RequestParam("TRND_NO") Long trndNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteByTrndNo(trndNo));
	}

	@RequestMapping("/process-item-srl-stock")
	public AppResponse processItemSrlStock(@RequestBody InTrndtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.processItemSrlStock(data));
	}

	@RequestMapping("/process-stock-qty")
	public AppResponse procGetStockQty(@RequestBody List<InTrndtl> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.procGetStockQty(dataList));
	}

	@RequestMapping("/remove-all-clear")
	public AppResponse deleteItemSrl(@RequestParam("TRND_NO") Long trndNo, @RequestParam("ITEM_NO") Long itemNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteItemSrl(trndNo, itemNo));
	}

	@RequestMapping("/proc-delete-chk-3")
	public AppResponse procDeleteeChk3(@RequestBody InItemsrl data) {
		return AppResponse.build(HttpStatus.OK).body(service.procDeleteeChk3(data));
	}

	@RequestMapping("/proc-delete-chk-2")
	public AppResponse procDeleteeChk2(@RequestBody InItemsrl data) {
		return AppResponse.build(HttpStatus.OK).body(service.procDeleteeChk2(data));
	}

	@RequestMapping("/proc-default-loc-qty-save")
	public AppResponse processDefaultLocQtySave(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.processDefaultLocQtySave(data));
	}

}
