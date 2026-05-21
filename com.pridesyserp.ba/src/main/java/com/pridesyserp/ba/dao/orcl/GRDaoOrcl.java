/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.dao.orcl;

import com.pridesyserp.ba.dao.GRDao;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Types;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author AZIZ
 */
@Repository
public class GRDaoOrcl implements GRDao {

    @Autowired
    private JdbcTemplate dbTemplate;
    private NamedParameterJdbcTemplate db;

    public GRDaoOrcl(NamedParameterJdbcTemplate _db) {
        db = _db;
    }

    @Override
    public List getTopCustomerByValue(String startDate, String endDate, Long companyNo, String rank) {

        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9001_TOP_CUSTOMER_BY_VALU");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_RANK", rank, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getTopProductByValue(String startDate, String endDate, Long companyNo, String rank) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9002_TOP_PRODUCT_BY_VALUE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_RANK", rank, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getTopPersonByValue(String startDate, String endDate, Long companyNo, String rank) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9003_TOP_PERSON_BY_VALUE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_RANK", rank, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getTopSalesPerson(String startDate, String endDate, Long companyNo, String rank) {

        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9004_TOP_SALES_PERSON");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_RANK", rank, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getProductionReportBySection(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9011_PROD_REPORT_BY_SEC");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getProductionReportByLine(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9012_PROD_REPORT_BY_LINE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getProductionAndWipReport(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9013_PROD_AND_WIP_REPORT");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getProductionReportByStyle(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9014_PROD_REPORT_BY_STYLE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getYearlyProduction(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9015_GET_YEARLY_PROD");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getYearlySewingProduction(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9016_YEARLY_SEWING_PROD");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getSewingDefectReport(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9017_SEWING_DEFECT_REPORT");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getSewingProductionDownTime(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9018_SEWING_PROD_DWN_TIME");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getOrderByBuyerValue(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9301_ORDER_BY_BUYER_ORDER");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getOrderByBuyerQty(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9302_ORDER_BY_BUYER_QTY");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getOrderValueByAccountHolder(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9303_ORDER_BY_ACC_HOLDER");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getOrderQtyByAccountHolder(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9304_ORDER_QTY_BY_AC_HLDR");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getMonthlyConfirmOrderValueGraph(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9305_MONTHLY_CONFIRM_ORDR");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_MONTH", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_MONTH", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getMonthlyConfirmOrderQty(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9306_MONTHLY_CONF_ORDR_QT");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_MONTH", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_MONTH", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getSupplierWisePI(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9307_SUPPLIER_WISE_PI");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getBuyerWisePI(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9308_BUYER_WISE_PI");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getBuyerWiseSP(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9401_BUYER_WISE_SP");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getAccountHolderWiseSample(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9402_AC_HOLDER_WISE_SAMPL");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getIssueWiseDownTime(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9501_ISSUE_WISE_DOWN_TIME");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getDownTimeByDepartment(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9502_DOWN_TIME_BY_DEPT");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getExportQuantityByBuyer(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9601_EXPORT_QTY_BY_BUYER");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getExfactortQtyByMonth(String startDate, String endDate, Long companyNo, Long buyerNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9602_EXFACTOR_QT_BY_MONTH");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_MONTH", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_MONTH", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_BUYER_NO", buyerNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getExfactortByMonth(String startDate, String endDate, Long companyNo, Long buyerNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9603_EXFACTOR_BY_MONTH");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_MONTH", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_MONTH", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_BUYER_NO", buyerNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getCuttingQtyByBuyer(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9701_CUTTING_QTY_BY_BUYER");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getCuttingQtyByDate(String startDate, String endDate, Long companyNo, Long buyerNo, Long prodBatchNo, Long orderNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9702_CUTTING_QTY_BY_DATE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_BUYER_NO", buyerNo, Types.BIGINT)
                .addValue("P_PROD_BATCH_NO", prodBatchNo, Types.BIGINT)
                .addValue("P_ORDER_NO", orderNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));

    }

    @Override
    public List getBuyerWiseSewing(String startDate, String endDate, Long companyNo, Long lineNo, String unitGroup) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9711_BUYER_WISE_SEWING");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_LINE_NO", lineNo, Types.BIGINT)
                .addValue("P_UNIT_GROUP", unitGroup, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getSewingByDate(String startDate, String endDate, Long companyNo, Long buyerNo, Long prodBatchNo, Long orderNo, Long lineNo, Long orderColorNo, String unitGroup) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9712_GET_SEWING_BY_DATE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_BUYER_NO", buyerNo, Types.BIGINT)
                .addValue("P_PROD_BATCH_NO", prodBatchNo, Types.BIGINT)
                .addValue("P_ORDER_NO", orderNo, Types.BIGINT)
                .addValue("P_ORDER_COLOR_NO", orderColorNo, Types.BIGINT)
                .addValue("P_LINE_NO", lineNo, Types.BIGINT)
                .addValue("P_UNIT_GROUP", unitGroup, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

}
