/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.controller;

import com.pridesyserp.ba.dao.GRDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "GRController")
@RequestMapping(value = {"/ba/gr"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class GRController {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    private GRDao dao;

    @Autowired
    public GRController(GRDao dao) {
        this.dao = dao;
    }

    private final String GR_9001 = "/GR_9001";
    private final String GR_9002 = "/GR_9002";
    private final String GR_9003 = "/GR_9003";
    private final String GR_9004 = "/GR_9004";
    private final String GR_9011 = "/GR_9011";
    private final String GR_9012 = "/GR_9012";
    private final String GR_9013 = "/GR_9013";
    private final String GR_9014 = "/GR_9014";
    private final String GR_9015 = "/GR_9015";
    private final String GR_9016 = "/GR_9016";
    private final String GR_9017 = "/GR_9017";
    private final String GR_9018 = "/GR_9018";
    private final String GR_9301 = "/GR_9301";
    private final String GR_9302 = "/GR_9302";
    private final String GR_9303 = "/GR_9303";
    private final String GR_9304 = "/GR_9304";
    private final String GR_9305 = "/GR_9305";
    private final String GR_9306 = "/GR_9306";
    private final String GR_9307 = "/GR_9307";
    private final String GR_9308 = "/GR_9308";
    private final String GR_9401 = "/GR_9401";
    private final String GR_9402 = "/GR_9402";
    private final String GR_9501 = "/GR_9501";
    private final String GR_9502 = "/GR_9502";
    private final String GR_9601 = "/GR_9601";
    private final String GR_9602 = "/GR_9602";
    private final String GR_9603 = "/GR_9603";
    private final String GR_9701 = "/GR_9701";
    private final String GR_9702 = "/GR_9702";
    private final String GR_9711 = "/GR_9711";
    private final String GR_9712 = "/GR_9712";

    @RequestMapping(GR_9001)
    public AppResponse getTopCustomer(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.RANK, defaultValue = "10") String rank) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopCustomerByValue(startDate, endDate, companyNo, rank));
    }

    @RequestMapping(GR_9002)
    public AppResponse getTopProduct(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.RANK, defaultValue = "10") String rank) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopProductByValue(startDate, endDate, companyNo, rank));
    }

    @RequestMapping(GR_9003)
    public AppResponse getTopPersonByValue(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.RANK, defaultValue = "10") String rank) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopPersonByValue(startDate, endDate, companyNo, rank));
    }

    @RequestMapping(GR_9004)
    public AppResponse getTopSalesPerson(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.RANK, defaultValue = "10") String rank) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopSalesPerson(startDate, endDate, companyNo, rank));
    }

    @RequestMapping(GR_9011)
    public AppResponse getProductionReport(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getProductionReportBySection(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9012)
    public AppResponse getProductionReportByLine(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getProductionReportByLine(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9013)
    public AppResponse getProductionAndWipReport(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getProductionAndWipReport(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9014)
    public AppResponse getProductionReportByStyle(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getProductionReportByStyle(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9015)
    public AppResponse getYearlyProdction(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getYearlyProduction(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9016)
    public AppResponse getYearlySewingProdction(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getYearlySewingProduction(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9017)
    public AppResponse getSewingDefectReport(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getSewingDefectReport(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9018)
    public AppResponse sewingProdDownTime(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getSewingProductionDownTime(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9301)
    public AppResponse getOrderByBuyerValue(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getOrderByBuyerValue(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9302)
    public AppResponse getOrderByBuyerQty(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getOrderByBuyerQty(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9303)
    public AppResponse getOrderValueByAccountHolder(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getOrderValueByAccountHolder(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9304)
    public AppResponse getOrderQtyByAccountHolder(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getOrderQtyByAccountHolder(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9305)
    public AppResponse getMonthlyConfirmOrderValueGraph(
            @RequestParam(value = KEY.START_MONTH) String startDate,
            @RequestParam(value = KEY.END_MONTH) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getMonthlyConfirmOrderValueGraph(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9306)
    public AppResponse getMonthlyConfirmOrderQty(
            @RequestParam(value = KEY.START_MONTH) String startDate,
            @RequestParam(value = KEY.END_MONTH) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getMonthlyConfirmOrderQty(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9307)
    public AppResponse getSupplierWisePI(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getSupplierWisePI(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9308)
    public AppResponse getBuyerWisePI(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getBuyerWisePI(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9401)
    public AppResponse getBuyerWiseSP(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getBuyerWiseSP(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9402)
    public AppResponse getAccountHolderWiseSample(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getAccountHolderWiseSample(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9501)
    public AppResponse getIssueWiseDownTime(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getIssueWiseDownTime(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9502)
    public AppResponse getDownTimeByDepartment(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getDownTimeByDepartment(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9601)
    public AppResponse getExportQuantityByBuyer(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getExportQuantityByBuyer(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9602)
    public AppResponse getExfactortQtyByMonth(
            @RequestParam(value = KEY.START_MONTH) String startDate,
            @RequestParam(value = KEY.END_MONTH) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.BUYER_NO) Long buyerNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getExfactortQtyByMonth(startDate, endDate, companyNo, buyerNo));
    }

    @RequestMapping(GR_9603)
    public AppResponse getExfactortByMonth(
            @RequestParam(value = KEY.START_MONTH) String startDate,
            @RequestParam(value = KEY.END_MONTH) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.BUYER_NO) Long buyerNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getExfactortByMonth(startDate, endDate, companyNo, buyerNo));
    }

    @RequestMapping(GR_9701)
    public AppResponse getCuttingQtyByBuyer(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getCuttingQtyByBuyer(startDate, endDate, companyNo));
    }

    @RequestMapping(GR_9702)
    public AppResponse getCuttingQtyByDate(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.BUYER_NO) Long buyerNo,
            @RequestParam(value = KEY.PROD_BATCH_NO) Long prodBatchNo,
            @RequestParam(value = KEY.ORDER_NO) Long oderNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getCuttingQtyByDate(startDate, endDate, companyNo, buyerNo, prodBatchNo, oderNo));
    }

    @RequestMapping(GR_9711)
    public AppResponse getBuyerWiseSewing(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.LINE_NO) Long lineNo,
            @RequestParam(value = KEY.UNIT_GROUP) String unitGroup) {
        return AppResponse.build(HttpStatus.OK).body(dao.getBuyerWiseSewing(startDate, endDate, companyNo, lineNo, unitGroup));
    }

    @RequestMapping(GR_9712)
    public AppResponse getSewingByDate(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.BUYER_NO) Long buyerNo,
            @RequestParam(value = KEY.PROD_BATCH_NO) Long prodBatchNo,
            @RequestParam(value = KEY.ORDER_NO) Long orderNo,
            @RequestParam(value = KEY.ORDER_COLOR_NO) Long orderColorNo,
            @RequestParam(value = KEY.LINE_NO) Long lineNo,
            @RequestParam(value = KEY.UNIT_GROUP) String unitGroup) {
        return AppResponse.build(HttpStatus.OK).body(dao.getSewingByDate(startDate, endDate, companyNo, buyerNo, prodBatchNo, orderNo, lineNo, orderColorNo, unitGroup));
    }

}
