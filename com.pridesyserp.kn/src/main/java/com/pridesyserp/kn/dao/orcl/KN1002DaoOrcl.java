package com.pridesyserp.kn.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.kn.dao.KN1002Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author masum
 */
@Repository
public class KN1002DaoOrcl implements KN1002Dao {

    @Autowired
    private NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Override
    public AppResponse insert(Map<String, Object> params) {

        String sql = "INSERT INTO GR_ORDERFAB (ORDERFAB_NO,\n"
                + "                         ORDER_NO,\n"
                + "                         FABRIC_NO,\n"
                + "                         ITEM_NO,\n"
                + "                         NOTE,\n"
                + "                         WIDTH,\n"
                + "                         RATE,\n"
                + "                         NOMINEE_STATUS,\n"
                + "                         SUPPLIER_NO,\n"
                + "                         SS_CREATOR,\n"
                + "                         SS_CREATED_ON,\n"
                + "                         SS_MODIFIER,\n"
                + "                         SS_MODIFIED_ON,\n"
                + "                         SS_OG_NO,\n"
                + "                         COMPANY_NO,\n"
                + "                         UNIT_CONVERSION,\n"
                + "                         PACK_UOM_NO,\n"
                + "                         UOM_NO,\n"
                + "                         CONSUMPTION_TYPE,\n"
                + "                         UNIT_CONSUM,\n"
                + "                         CONSUM_UNIT,\n"
                + "                         WASTAGE_PCT,\n"
                + "                         BULK_CONSUM,\n"
                + "                         BULK_WASTAGE_PCT,\n"
                + "                         BUDGET_ITEM_NO,\n"
                + "                         CURRENCY_NO,\n"
                + "                         USEDPLACE_NO,\n"
                + "                         COLOR_FACT_TYPE,\n"
                + "                         DEFAULT_FAB_COLOR,\n"
                + "                         APPROVE_FLAG,\n"
                + "                         APPROVE_BY,\n"
                + "                         APPROVE_DATE,\n"
                + "                         SUBMIT_BY,\n"
                + "                         SUBMIT_DATE,\n"
                + "                         ORDERBUDGETDTL_NO,\n"
                + "                         STATUS_NO,\n"
                + "                         SEND_BACK_STATUS_NO,\n"
                + "                         ALLOCATION_NO,\n"
                + "                         COLORGROUP_FLAG,\n"
                + "                         GSM,\n"
                + "                         FAB_OPT,\n"
                + "                         PO_FACT,\n"
                + "                         AMENDMENT_NO,\n"
                + "                         AMENDMENT_DATE,\n"
                + "                         CONSUM_PCS,\n"
                + "                         APPROVED_FLAG,\n"
                + "                         ORDERDTL_NO,\n"
                + "                         DYEING_TYPE,\n"
                + "                         PAYMENTTERM_NO,\n"
                + "                         STRIPE_FLAG,\n"
                + "                         EXPECTED_DATE)\n"
                + "     VALUES ( F_SEQUENCE('S_GR_ORDERFAB'),\n"
                + "             :ORDER_NO,\n"
                + "             :FABRIC_NO,\n"
                + "             :ITEM_NO,\n"
                + "             :NOTE,\n"
                + "             :WIDTH,\n"
                + "             :RATE,\n"
                + "             :NOMINEE_STATUS,\n"
                + "             :SUPPLIER_NO,\n"
                + auth.getUserNo()
                + "             ,TO_CHAR (SYSDATE, 'DD-MON-RR HH24:MI:SS'),\n"
                + "             NULL,\n"
                + "             NULL,\n"
                + auth.getCompanyNo() + ","
                + +auth.getCompanyNo()
                + "             ,:UNIT_CONVERSION,\n"
                + "             :PACK_UOM_NO,\n"
                + "             :UOM_NO,\n"
                + "             :CONSUMPTION_TYPE,\n"
                + "             :UNIT_CONSUM,\n"
                + "             :CONSUM_UNIT,\n"
                + "             :WASTAGE_PCT,\n"
                + "             :BULK_CONSUM,\n"
                + "             :BULK_WASTAGE_PCT,\n"
                + "             :BUDGET_ITEM_NO,\n"
                + "             :CURRENCY_NO,\n"
                + "             :USEDPLACE_NO,\n"
                + "             :COLOR_FACT_TYPE,\n"
                + "             :DEFAULT_FAB_COLOR,\n"
                + "             :APPROVE_FLAG,\n"
                + "             :APPROVE_BY,\n"
                + "             :APPROVE_DATE,\n"
                + "             :SUBMIT_BY,\n"
                + "             :SUBMIT_DATE,\n"
                + "             :ORDERBUDGETDTL_NO,\n"
                + "             :STATUS_NO,\n"
                + "             :SEND_BACK_STATUS_NO,\n"
                + "             :ALLOCATION_NO,\n"
                + "             :COLORGROUP_FLAG,\n"
                + "             :GSM,\n"
                + "             :FAB_OPT,\n"
                + "             :PO_FACT,\n"
                + "             :AMENDMENT_NO,\n"
                + "             :AMENDMENT_DATE,\n"
                + "             :CONSUM_PCS,\n"
                + "             :APPROVED_FLAG,\n"
                + "             :ORDERDTL_NO,\n"
                + "             :DYEING_TYPE,\n"
                + "             :PAYMENTTERM_NO,\n"
                + "             :STRIPE_FLAG,\n"
                + "             :EXPECTED_DATE)";
        try {
            db.update(sql, params); 
            return AppResponse.build(HttpStatus.OK).message("Insertion successful.").body(params);
        } catch (Exception e) { 
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).message(e.getMessage());
        }

    }

    @Override
    public AppResponse update(Map<String, Object> params) {

        String sql = "UPDATE GR_ORDERFAB\n"
                + "   SET ORDER_NO = :ORDER_NO,\n"
                + "       FABRIC_NO = :FABRIC_NO,\n"
                + "       ITEM_NO = :ITEM_NO,\n"
                + "       NOTE = :NOTE,\n"
                + "       WIDTH = :WIDTH,\n"
                + "       RATE = :RATE,\n"
                + "       NOMINEE_STATUS = :NOMINEE_STATUS,\n"
                + "       SUPPLIER_NO = :SUPPLIER_NO,\n"
                + "       SS_MODIFIER = " + auth.getUserNo()
                + "       ,SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-RR HH24:MI:SS'),\n"
                + "       SS_OG_NO = " + auth.getCompanyNo()
                + "       ,COMPANY_NO = " + auth.getCompanyNo()
                + "       ,UNIT_CONVERSION = :UNIT_CONVERSION,\n"
                + "       PACK_UOM_NO = :PACK_UOM_NO,\n"
                + "       UOM_NO = :UOM_NO,\n"
                + "       CONSUMPTION_TYPE = :CONSUMPTION_TYPE,\n"
                + "       UNIT_CONSUM = :UNIT_CONSUM,\n"
                + "       CONSUM_UNIT = :CONSUM_UNIT,\n"
                + "       WASTAGE_PCT = :WASTAGE_PCT,\n"
                + "       BULK_CONSUM = :BULK_CONSUM,\n"
                + "       BULK_WASTAGE_PCT = :BULK_WASTAGE_PCT,\n"
                + "       BUDGET_ITEM_NO = :BUDGET_ITEM_NO,\n"
                + "       CURRENCY_NO = :CURRENCY_NO,\n"
                + "       USEDPLACE_NO = :USEDPLACE_NO,\n"
                + "       COLOR_FACT_TYPE = :COLOR_FACT_TYPE,\n"
                + "       DEFAULT_FAB_COLOR = :DEFAULT_FAB_COLOR,\n"
                + "       APPROVE_FLAG = :APPROVE_FLAG,\n"
                + "       APPROVE_BY = :APPROVE_BY,\n"
				+ "       APPROVE_DATE = TO_DATE(:APPROVE_DATE, 'YYYY-MM-DD'),\n"
                + "       SUBMIT_BY = :SUBMIT_BY,\n"
				+ "       SUBMIT_DATE = TO_DATE(:SUBMIT_DATE, 'YYYY-MM-DD'),\n"
                + "       ORDERBUDGETDTL_NO = :ORDERBUDGETDTL_NO,\n"
                + "       STATUS_NO = :STATUS_NO,\n"
                + "       SEND_BACK_STATUS_NO = :SEND_BACK_STATUS_NO,\n"
                + "       ALLOCATION_NO = :ALLOCATION_NO,\n"
                + "       COLORGROUP_FLAG = :COLORGROUP_FLAG,\n"
                + "       GSM = :GSM,\n"
                + "       FAB_OPT = :FAB_OPT,\n"
                + "       PO_FACT = :PO_FACT,\n"
                + "       AMENDMENT_NO = :AMENDMENT_NO,\n"
				+ "       AMENDMENT_DATE = TO_DATE(:AMENDMENT_DATE, 'YYYY-MM-DD'),\n"
                + "       CONSUM_PCS = :CONSUM_PCS,\n"
                + "       APPROVED_FLAG = :APPROVED_FLAG,\n"
                + "       ORDERDTL_NO = :ORDERDTL_NO,\n"
                + "       DYEING_TYPE = :DYEING_TYPE,\n"
                + "       PAYMENTTERM_NO = :PAYMENTTERM_NO,\n"
                + "       STRIPE_FLAG = :STRIPE_FLAG,\n"
				+ "       EXPECTED_DATE = TO_DATE(:EXPECTED_DATE, 'YYYY-MM-DD')\n"
                + " WHERE ORDERFAB_NO = :ORDERFAB_NO";

        try {
            db.update(sql, params); 
            return AppResponse.build(HttpStatus.OK).message("Updatation successful.").body(params);
        } catch (Exception e) { 
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).message(e.getMessage());
  
        }

    }

    @Override
    public AppResponse delete(Map<String, Object> params) {

        String sql = "DELETE FROM GR_ORDERFAB WHERE ORDERFAB_NO = :ORDERFAB_NO";

        try {
            db.update(sql, params); 
            return AppResponse.build(HttpStatus.OK).message("Deletation successful.");
        } catch (Exception e) {
             return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).message(e.getMessage());
        }

    }

}
