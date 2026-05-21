/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.dao;

import java.util.List;

/**
 *
 * @author AZIZ
 */
public interface GRDao extends BaseDao {

    List getTopCustomerByValue(String startDate, String endDate, Long companyNo, String rank);

    List getTopProductByValue(String startDate, String endDate, Long companyNo, String rank);

    List getTopPersonByValue(String startDate, String endDate, Long companyNo, String rank);

    List getTopSalesPerson(String startDate, String endDate, Long companyNo, String rank);

    List getProductionReportBySection(String startDate, String endDate, Long companyNo);

    List getProductionReportByLine(String startDate, String endDate, Long companyNo);

    List getProductionAndWipReport(String startDate, String endDate, Long companyNo);

    List getProductionReportByStyle(String startDate, String endDate, Long companyNo);

    List getYearlyProduction(String startDate, String endDate, Long companyNo);

    List getYearlySewingProduction(String startDate, String endDate, Long companyNo);

    List getSewingDefectReport(String startDate, String endDate, Long companyNo);

    List getSewingProductionDownTime(String startDate, String endDate, Long companyNo);

    List getOrderByBuyerValue(String startDate, String endDate, Long companyNo);

    List getOrderByBuyerQty(String startDate, String endDate, Long companyNo);

    List getOrderValueByAccountHolder(String startDate, String endDate, Long companyNo);

    List getOrderQtyByAccountHolder(String startDate, String endDate, Long companyNo);

    List getMonthlyConfirmOrderValueGraph(String startDate, String endDate, Long companyNo);

    List getMonthlyConfirmOrderQty(String startDate, String endDate, Long companyNo);

    List getSupplierWisePI(String startDate, String endDate, Long companyNo);

    List getBuyerWisePI(String startDate, String endDate, Long companyNo);

    List getBuyerWiseSP(String startDate, String endDate, Long companyNo);

    List getAccountHolderWiseSample(String startDate, String endDate, Long companyNo);

    List getIssueWiseDownTime(String startDate, String endDate, Long companyNo);

    List getDownTimeByDepartment(String startDate, String endDate, Long companyNo);

    List getExportQuantityByBuyer(String startDate, String endDate, Long companyNo);

    List getExfactortQtyByMonth(String startDate, String endDate, Long companyNo, Long buyerNo);

    List getExfactortByMonth(String startDate, String endDate, Long companyNo, Long buyerNo);

    List getCuttingQtyByBuyer(String startDate, String endDate, Long companyNo);

    List getCuttingQtyByDate(String startDate, String endDate, Long companyNo, Long buyerNo, Long prodBatchNo, Long orderNo);

    List getBuyerWiseSewing(String startDate, String endDate, Long companyNo, Long lineNo, String unitGroup);

    List getSewingByDate(String startDate, String endDate, Long companyNo, Long buyerNo, Long prodBatchNo, Long orderNo, Long lineNo, Long orderColorNo, String unitGroup);

}
