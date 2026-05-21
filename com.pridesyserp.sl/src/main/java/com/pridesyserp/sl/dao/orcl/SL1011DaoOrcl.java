/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1011Dao;
import com.pridesyserp.sl.jpa.entity.SlPi;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class SL1011DaoOrcl implements SL1011Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SL1011DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<Map> saveApproveFlag(List<SlPi> slpiList) {

        List<Map> response = new ArrayList<>();

        for (SlPi master : slpiList) {

            Map<String, Object> param = new HashMap();
            param.put("P_PI_NO", master.PI_NO);
            param.put("P_CONTRACT_NO", master.CONTRACT_NO);
            param.put("P_SUM_ALL", master.SUM_ALL);
            param.put("P_CHECK_FLAG", master.CHECK_FLAG);
            param.put("P_AMENDMENT_NO", master.AMENDMENT_NO);
            param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);

            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());

            Map result = spRepo.callProcedure(null, "PS_SL1011_APPROVE_FLAG", param);

            response.add(result);
        }

        return response;

    }

    @Override
    public List<Map> saveCreateAmendent(List<SlPi> slpiList) {

        List<Map> response = new ArrayList<>();

        for (SlPi master : slpiList) {
            Map<String, Object> param = new HashMap();
            param.put("P_PI_NO", master.PI_NO);
            param.put("P_AMENDMENT_DATE", master.AMENDMENT_DATE);
            param.put("P_CONTRACT_NO", master.CONTRACT_NO);
            param.put("P_DOC_FLAG", master.DOC_FLAG);

            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());

            Map result = spRepo.callProcedure(null, "PS_SL1011_CREATE_AMENDMENT", param);
            response.add(result);
        }

        return response;
    }

    @Override
    public Map<String, Object> convertToActualPi(List<Map<String, Object>> listData) {
        List<String> failedPi = new ArrayList<String>();
        List<Map<String, Object>> successPi = new ArrayList<Map<String, Object>>();
        Map<String, Object> response = new HashMap<>();

        for (Map<String, Object> data : listData) {
            Map<String, Object> param = new HashMap();
            param.put("P_PI_NO", data.get("PI_NO"));
            param.put("P_ADV_PIDTL_NO", data.get("PIDTL_NO"));
            param.put("P_OPT", data.get("OPT"));
            param.put("P_DC_QTY", data.get("DC_QTY"));
            param.put("P_DO_QTY", data.get("DO_QTY"));
            param.put("P_PI_QTY", data.get("PI_QTY"));

            param.put("G_COMPANY_NO", auth.getCompanyNo());
            param.put("G_USER_NO", auth.getUserNo());

            try {
                Map result = spRepo.callProcedure(null, "PS_SL1011_CONVERT_TO_ACTUAL_PI", param);

                if (result.get("P_OUT_CODE").equals("001")) {
                    successPi.add(result);
                } else {
                    failedPi.add(data.get("PI_ID").toString());
                }

            } catch (Exception e) {
                failedPi.add(data.get("PI_ID").toString());
            }

        }

        if (failedPi.size() > 0) {
            String failedIds = String.join(", ", failedPi);
            response.put("failedPi", failedIds);
        } else {
            response.put("failedPi", "");
        }

        response.put("successPi", successPi);

        return response;

    }

    @Override
    public String getPiId(SlPi master) {
        String piId = "";
        Map<String, Object> param = new HashMap();
        param.put("P_PI_DATE", master.PI_DATE);
        param.put("P_CUST_ID", master.CUSTOMER_ID);
        param.put("P_PI_PAYMENT", master.PI_PAYMENT);

        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PG_SL1011_PI_ID", param);

        if (result != null && result.get("P_PI_ID") != null) {
            piId = result.get("P_PI_ID").toString();
        }

        return piId;
    }

    @Override
    public void slpiPostInsert(SlPi master) {
        Map<String, Object> param = new HashMap();
        param.put("P_PI_NO", master.PI_NO);
        param.put("P_BU_NO", master.BU_NO);

        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PG_SL1011_SLPI_POST_INSERT", param);
    }

    @Override
    public Map sl1011PiPreInsert(Map<String, Object> request) {
        Map<String, Object> param = new HashMap();
        param.put("P_PI_DATE", request.get("PI_DATE"));
        param.put("P_PI_ID", request.get("PI_ID"));
        param.put("P_CUSTOMER_ID", request.get("CUSTOMER_ID"));
        param.put("P_EXPIRY_DATE", request.get("EXPIRY_DATE"));
        param.put("P_CUSTOMER_NO", request.get("CUSTOMER_NO"));
        param.put("P_PI_PAYMENT", request.get("PI_PAYMENT"));
        param.put("P_OWN_BANKDTL_NO", request.get("OWN_BANKDTL_NO"));
        param.put("P_CUR_NO", request.get("CUR_NO"));
        param.put("P_EXCHANGE_RATE", request.get("EXCHANGE_RATE"));
        param.put("P_SALES_EMP_NO", request.get("SALES_EMP_NO"));
        param.put("P_PITYPE_NO", request.get("PITYPE_NO"));
        param.put("P_BU_NO", request.get("BU_NO"));
        
        Map result = spRepo.callProcedure("PG_SL1011_PI_PRE_INSERT", param);
        return result;
    }

    @Override
    public Map sl1011PiPreUpdate(Map<String, Object> request) {
        Map<String, Object> param = new HashMap();
        param.put("P_PI_NO", request.get("PI_NO"));
        param.put("P_PI_DATE", request.get("PI_DATE"));
        param.put("P_PI_ID", request.get("PI_ID"));
        param.put("P_CUSTOMER_ID", request.get("CUSTOMER_ID"));
        param.put("P_EXPIRY_DATE", request.get("EXPIRY_DATE"));
        param.put("P_CUSTOMER_NO", request.get("CUSTOMER_NO"));
        param.put("P_PI_PAYMENT", request.get("PI_PAYMENT"));
        param.put("P_OWN_BANKDTL_NO", request.get("OWN_BANKDTL_NO"));
        param.put("P_CUR_NO", request.get("CUR_NO"));
        param.put("P_EXCHANGE_RATE", request.get("EXCHANGE_RATE"));
        param.put("P_SALES_EMP_NO", request.get("SALES_EMP_NO"));
        param.put("P_PITYPE_NO", request.get("PITYPE_NO"));

        Map result = spRepo.callProcedure("PG_SL1011_PI_PRE_UPDATE", param);
        return result;
    }

    @Override
    public Map sl1011PiPreDelete(Map<String, Object> request) {
        Map<String, Object> param = new HashMap();
        param.put("P_PI_NO", request.get("PI_NO"));
        param.put("P_STATUS_NO", request.get("STATUS_NO"));

        Map result = spRepo.callProcedure("PG_SL1011_PI_PRE_DELETE", param);
        return result;
    }

    @Override
    public Map sl1011PiDtlPreInsert(Map<String, Object> data) {
        Map<String, Object> param = new HashMap();
        param.put("P_ALTERNET_QTY", data.get("ALTERNET_QTY"));
        param.put("P_ITEM_NO", data.get("ITEM_NO"));
        param.put("P_QTY", data.get("QTY"));
        param.put("P_UNIT_CONVERSION", data.get("UNIT_CONVERSION"));
        param.put("P_RATE", data.get("RATE"));
        param.put("P_ORDER_NO", data.get("ORDER_NO"));
        param.put("P_ITEM_NAME", data.get("ITEM_NAME"));
        param.put("P_GMT_STYLE", data.get("GMT_STYLE"));
        param.put("P_ORDER_REF", data.get("ORDER_REF"));
        param.put("P_ORGANIC_TYPE", data.get("ORGANIC_TYPE"));

        Map result = spRepo.callProcedure("PG_SL1011_PIDTL_PRE_INSERT", param);
        return result;
    }

    @Override
    public Map sl1011PiDtlPreUpdate(Map<String, Object> data) {
        Map<String, Object> param = new HashMap();
        param.put("P_PI_NO", data.get("PI_NO"));
        param.put("P_PIDTL_NO", data.get("PIDTL_NO"));
        param.put("P_ITEM_NO", data.get("ITEM_NO"));
        param.put("P_QTY", data.get("QTY"));
        param.put("P_UNIT_CONVERSION", data.get("UNIT_CONVERSION"));
        param.put("P_RATE", data.get("RATE"));
        param.put("P_ORDER_NO", data.get("ORDER_NO"));
        param.put("P_ITEM_NAME", data.get("ITEM_NAME"));
        param.put("P_GMT_STYLE", data.get("GMT_STYLE"));
        param.put("P_ORDER_REF", data.get("ORDER_REF"));
        param.put("P_ORGANIC_TYPE", data.get("ORGANIC_TYPE"));

        Map result = spRepo.callProcedure("PG_SL1011_PIDTL_PRE_UPDATE", param);
        return result;
    }

    @Override
    public Map sl1011PiDtlPreDelete(Map<String, Object> data) {
        Map<String, Object> param = new HashMap();
        param.put("P_PI_NO", data.get("PI_NO"));
        param.put("P_STATUS_NO", data.get("STATUS_NO"));
        param.put("P_REF_PIDTL_NO", data.get("REF_PIDTL_NO"));
        param.put("P_ITEM_NO", data.get("ITEM_NO"));

        Map result = spRepo.callProcedure("PG_SL1011_PIDTL_PRE_DELETE", param);
        return result;
    }
}