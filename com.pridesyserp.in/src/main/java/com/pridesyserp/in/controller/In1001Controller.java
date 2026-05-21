/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.jpa.entity.InStoreitem;
import com.pridesyserp.in.service.IN1001Service;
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
 * @author LENOVO
 */

@RestController(value = "In1001Controller")
@RequestMapping(value = {"/in/in1001"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1001Controller extends BaseController {

    @Autowired
    IN1001Service service;

    @RequestMapping("/save-pack")
    public AppResponse saveLocation(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePack(data));
    }

    @RequestMapping("/save-uom")
    public AppResponse saveUom(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveUom(dataList));
    }

    @RequestMapping("/remove-pack")
    public AppResponse delete(
            @RequestParam("PACK_NO") Long gatepasReturnNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(gatepasReturnNo));
    }

    @RequestMapping("/save-store-item")
    public AppResponse saveStoreItem(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItem(data));
    }
    
    @RequestMapping("/update-store-item-by-modal")
    public AppResponse updateStoreItemByModal(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.updateStoreItemByModal(data));
    }

    @RequestMapping("/save-item-order-type-acc")
    public AppResponse saveItemOrdertypeAcc(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItemOrdertypeAcc(dataList));
    }
    
     @RequestMapping("/save-item-bu-acc")
    public AppResponse saveItemBuAcc(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItemBuAcc(dataList));
    }

    @RequestMapping("/remove-item")
    public AppResponse deleteItem(
            @RequestParam("ITEM_NO") Long itemNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteItem(itemNo));
    }

    @RequestMapping("/create-store-item")
    public AppResponse createStoreItem(@RequestBody InItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.createStoreItem(data));
    }

    @RequestMapping("/create-assign-all")
    public AppResponse createAssignAll(@RequestBody InItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.createAssignAll(data));
    }

    @RequestMapping("/create-assign-group-module")
    public AppResponse createAssignGroupModule(@RequestBody InItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.createAssignGroupModule(data));
    }

    @RequestMapping("/proc-bu-acc-apply")
    public AppResponse procBuAccApply(@RequestBody InItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.procBuAccApply(data));
    }

    @RequestMapping("/proc-order-type-acc-apply")
    public AppResponse procOrderTypeAccApply(@RequestBody InItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.procOrderTypeAccApply(data));
    }

    @RequestMapping("/proc-assign-group")
    public AppResponse procAssignGroup(@RequestBody InStoreitem data) {
        return AppResponse.build(HttpStatus.OK).body(service.procAssignGroup(data));
    }

    @RequestMapping("/proc-store-acc-apply")
    public AppResponse procStoreAccApply(@RequestBody InItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.procStoreAccApply(data));
    }

    @RequestMapping("/save-item-discount-range")
    public AppResponse saveItemdiscountRanges(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItemdiscountRanges(dataList));
    }

    @RequestMapping("/save-company-item-price")
    public AppResponse saveCompanyItemprice(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCompanyItemprice(dataList));
    }

    @RequestMapping("/save-item-sale-price-range")
    public AppResponse saveItemsalespriceRange(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItemsalespriceRange(dataList));
    }
    
    @RequestMapping("/save-in-item-element")
    public AppResponse saveInItemElement(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInItemElement(dataList));
    }

    @RequestMapping("/save-in-item-barcode")
    public AppResponse saveInItemBarcode(@RequestBody List<Map<String, Object>> master) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInItemBarcode(master));
    }
    
    @RequestMapping("/save-in-manufacturer")
    public AppResponse saveInManufacturer(@RequestBody List<Map<String, Object>> master) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInManufacturer(master));
    }
}
