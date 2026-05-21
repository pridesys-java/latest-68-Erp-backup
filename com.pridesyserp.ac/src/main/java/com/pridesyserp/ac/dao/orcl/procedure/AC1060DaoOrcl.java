/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1060Dao;
import com.pridesyserp.ac.model.BankLoan;
import com.pridesyserp.ac.model.BankLoanDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1060DaoOrcl implements AC1060Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;
    
    @Autowired
    private KeyDao keyDao;

    @Autowired
    public AC1060DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

  

   

    @Override
    public BankLoan saveBankLoan(BankLoan bankLoan) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        params.put("BANKLOAN_ID", bankLoan.BANKLOAN_ID);
        params.put("BANKLOAN_NO", bankLoan.BANKLOAN_NO);
        params.put("BANK_NO", bankLoan.BANK_NO);
        params.put("LOAN_TYPE_NO", bankLoan.LOAN_TYPE_NO);
        params.put("LOAN_NO", bankLoan.LOAN_NO);
        params.put("ACC_NO", bankLoan.ACC_NO);
        params.put("LOAN_START_DATE", bankLoan.LOAN_START_DATE);
        params.put("PRINCIPAL_AMOUTN", bankLoan.PRINCIPAL_AMOUTN);
        params.put("PAYMENT_POLICY", bankLoan.PAYMENT_POLICY);
        params.put("ANNUAL_INTAREST_RATE", bankLoan.ANNUAL_INTAREST_RATE);
        params.put("INTEREST_TYPE", bankLoan.INTEREST_TYPE);
        params.put("LOAN_PERIOD", bankLoan.LOAN_PERIOD);
        params.put("NO_OF_PAYMENT_PER_YEAR", bankLoan.NO_OF_PAYMENT_PER_YEAR);
        params.put("IMPORT_LC_NO", bankLoan.IMPORT_LC_NO);
        params.put("IMPORT_LC_DATE", bankLoan.IMPORT_LC_DATE);
        params.put("INTEREST_TYPE", bankLoan.INTEREST_TYPE);
        params.put("CONTRACT_NO", bankLoan.CONTRACT_NO);
        params.put("EXPORT_LC_DATE", bankLoan.EXPORT_LC_DATE);
        params.put("COST_CENTER_NO", bankLoan.COST_CENTER_NO);
        params.put("LOAN_NATURE", bankLoan.LOAN_NATURE);
        params.put("LOAN_CATEGORY", bankLoan.LOAN_CATEGORY);
        params.put("LOAN_ID", bankLoan.LOAN_ID);
        params.put("APPROVED_STATUS", bankLoan.APPROVED_STATUS);

        params.put("LOAN_TYPE_DIS", bankLoan.LOAN_TYPE_DIS);
        params.put("LOAN_NATURE_DIS", bankLoan.LOAN_NATURE_DIS);
        params.put("INTEREST_TYPE_DIS", bankLoan.INTEREST_TYPE_DIS);
        params.put("PAYMENT_POLICY_DIS", bankLoan.PAYMENT_POLICY_DIS);
        params.put("CATEGORY_DIS", bankLoan.CATEGORY_DIS);
        params.put("BANK_NAME", bankLoan.BANK_NAME);
        params.put("BANK_NO", bankLoan.BANK_NO);
        params.put("LEDGER", bankLoan.LEDGER);
        params.put("COST_NAME", bankLoan.COST_NAME);
        params.put("LC_DOCUMENT_ID", bankLoan.LC_DOCUMENT_ID);

        params.put("SS_CREATOR", bankLoan.SS_CREATOR);
        params.put("SS_OG_NO", bankLoan.SS_OG_NO);
        params.put("COMPANY_NO", bankLoan.COMPANY_NO);
        params.put("SS_MODIFIER", bankLoan.SS_MODIFIER);

        if (bankLoan.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
           // Map<String, Object> params1 = new HashMap<>();
          //  bankLoan.BANKLOAN_NO = db.queryForObject(" SELECT S_AC_BANKLOAN.NEXTVAL FROM DUAL ", params1, String.class);
            bankLoan.BANKLOAN_NO = String.valueOf(keyDao.getPk("AC_BANKLOAN"));
            params.put("BANKLOAN_NO", bankLoan.BANKLOAN_NO);

            sql.append("    INSERT INTO AC_BANKLOAN (");
            sql.append("    BANKLOAN_NO,");
            sql.append("    BANKLOAN_ID,");
            sql.append("    BANK_NO,");
            sql.append("    LOAN_TYPE_NO,");
            sql.append("    LOAN_NO,");
            sql.append("    ACC_NO,");
            sql.append("    LOAN_START_DATE,");
            sql.append("    PRINCIPAL_AMOUTN,");
            sql.append("    PAYMENT_POLICY,");
            sql.append("    ANNUAL_INTAREST_RATE,");
            sql.append("    INTEREST_TYPE,");
            sql.append("    LOAN_PERIOD,");
            sql.append("    NO_OF_PAYMENT_PER_YEAR,");
            sql.append("    IMPORT_LC_NO,");
            sql.append("    IMPORT_LC_DATE,");
            sql.append("    CONTRACT_NO,");
            sql.append("    EXPORT_LC_DATE,");
            sql.append("    COST_CENTER_NO,");
            sql.append("    SS_CREATOR,");
             sql.append("   SS_CREATED_ON,");
            sql.append("    SS_OG_NO,");
            sql.append("    COMPANY_NO,");
            sql.append("    LOAN_NATURE,");
            sql.append("    LOAN_CATEGORY,");
            sql.append("    LOAN_ID,");
            sql.append("    APPROVED_STATUS )");
            sql.append("    VALUES ( :BANKLOAN_NO,");
            sql.append("    :BANKLOAN_ID,");
            sql.append("    :BANK_NO,");
            sql.append("    :LOAN_TYPE_NO,");
            sql.append("    :LOAN_NO,");

            sql.append("    :ACC_NO,");
            sql.append("    :LOAN_START_DATE,");
            sql.append("    :PRINCIPAL_AMOUTN,");
            sql.append("    :PAYMENT_POLICY,");
            sql.append("    :ANNUAL_INTAREST_RATE,");
            sql.append("    :INTEREST_TYPE,");
            sql.append("    :LOAN_PERIOD,");
            sql.append("    :NO_OF_PAYMENT_PER_YEAR,");
            sql.append("    :IMPORT_LC_NO,");
            sql.append("    :IMPORT_LC_DATE,");
            sql.append("    :CONTRACT_NO,");
            sql.append("    :EXPORT_LC_DATE,");
            sql.append("    :COST_CENTER_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO,");
            sql.append("    :COMPANY_NO,");
            sql.append("    :LOAN_NATURE,");
            sql.append("    :LOAN_CATEGORY,");
            sql.append("    :LOAN_ID,");
            sql.append("    :APPROVED_STATUS )");

            db.update(sql.toString(), params);
            bankLoan.SQL_STATE = KEY.SQL_UPDATE;
        } else if (bankLoan.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();

            sql.append("    UPDATE AC_BANKLOAN SET");
            sql.append("    BANKLOAN_ID = :BANKLOAN_ID,");
            sql.append("    BANK_NO = :BANK_NO,");
            sql.append("    LOAN_TYPE_NO = :LOAN_TYPE_NO,");
            sql.append("    LOAN_NO = :LOAN_NO,");
            sql.append("    ACC_NO = :ACC_NO,");
            sql.append("    LOAN_START_DATE = :LOAN_START_DATE,");
            sql.append("    PRINCIPAL_AMOUTN = :PRINCIPAL_AMOUTN,");
            sql.append("    PAYMENT_POLICY = :PAYMENT_POLICY,");
            sql.append("    ANNUAL_INTAREST_RATE = :ANNUAL_INTAREST_RATE,");
            sql.append("    INTEREST_TYPE = :INTEREST_TYPE,");
            sql.append("    LOAN_PERIOD = :LOAN_PERIOD,");
            sql.append("    NO_OF_PAYMENT_PER_YEAR = :NO_OF_PAYMENT_PER_YEAR,");
            sql.append("    IMPORT_LC_NO = :IMPORT_LC_NO,");
            sql.append("    IMPORT_LC_DATE = :IMPORT_LC_DATE,");
            sql.append("    CONTRACT_NO = :CONTRACT_NO,");
            sql.append("    EXPORT_LC_DATE = :EXPORT_LC_DATE,");
            sql.append("    COST_CENTER_NO = :COST_CENTER_NO,");
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
           // sql.append("    SS_OG_NO = :SS_OG_NO,");
           // sql.append("    COMPANY_NO = :COMPANY_NO,");
            sql.append("    LOAN_NATURE = :LOAN_NATURE,");
            sql.append("    LOAN_CATEGORY = :LOAN_CATEGORY,");
            sql.append("    LOAN_ID = :LOAN_ID,");
            sql.append("    APPROVED_STATUS = :APPROVED_STATUS");
            sql.append("    WHERE BANKLOAN_NO = :BANKLOAN_NO");

            db.update(sql.toString(), params);
        } else if (bankLoan.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append("    DELETE FROM AC_BANKLOAN WHERE BANKLOAN_NO = :BANKLOAN_NO");
            db.update(sql.toString(), params);
        }

        BankLoan.BANK_NUMBER = bankLoan.BANKLOAN_NO;
        return bankLoan;
    }

    @Override
    public BankLoanDtl saveBankLoanDtl(BankLoanDtl bankLoanDtl) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("BANKLOAN_NO", bankLoanDtl.BANKLOAN_NO);
        params.put("LOANDTL_NO", bankLoanDtl.LOANDTL_NO);
        params.put("PAYMENT_DATE", bankLoanDtl.PAYMENT_DATE);
        params.put("OPENING_BALANCE", bankLoanDtl.OPENING_BALANCE);
        params.put("SCHEDULE_PAYMENT", bankLoanDtl.SCHEDULE_PAYMENT);
        params.put("AMOUNT", bankLoanDtl.AMOUNT);
        params.put("INTEREST", bankLoanDtl.INTEREST);
        params.put("EXTRA_PAYMENT", bankLoanDtl.EXTRA_PAYMENT);
        params.put("TOTAL_PAYMENT", bankLoanDtl.TOTAL_PAYMENT);
        params.put("CLOSING_BALANCE", bankLoanDtl.CLOSING_BALANCE);
        params.put("CUMULATIVE_INTEREST", bankLoanDtl.CUMULATIVE_INTEREST);

        params.put("SS_CREATOR", bankLoanDtl.SS_CREATOR);
        params.put("SS_OG_NO", bankLoanDtl.SS_OG_NO);
        params.put("COMPANY_NO", bankLoanDtl.COMPANY_NO);
        params.put("SS_MODIFIER", bankLoanDtl.SS_MODIFIER);
        if (bankLoanDtl.SQL_STATE == KEY.SQL_INSERT) {
           // Map<String, Object> params1 = new HashMap<>();
            //bankLoanDtl.LOANDTL_NO = db.queryForObject(" SELECT S_AC_BANKDTL.NEXTVAL  FROM DUAL ", params1, String.class);
            bankLoanDtl.LOANDTL_NO = String.valueOf(keyDao.getPk("AC_BANKLOANDTL"));
            params.put("LOANDTL_NO", bankLoanDtl.LOANDTL_NO);

            sql.append("    INSERT INTO AC_BANKLOANDTL (");
            sql.append("    LOANDTL_NO,");
            sql.append("    BANKLOAN_NO,");
            sql.append("    PAYMENT_DATE,");
            sql.append("    OPENING_BALANCE,");
            sql.append("    SCHEDULE_PAYMENT,");
            sql.append("    AMOUNT,");
            sql.append("    INTEREST,");
            sql.append("    EXTRA_PAYMENT,");
            sql.append("    TOTAL_PAYMENT,");
            sql.append("    CLOSING_BALANCE,");
            sql.append("    CUMULATIVE_INTEREST,");
            sql.append("    SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("    SS_OG_NO,");
            sql.append("    COMPANY_NO )");
            sql.append("    VALUES ( :LOANDTL_NO,");
            sql.append("    :BANKLOAN_NO,");
            sql.append("    :PAYMENT_DATE,");
            sql.append("    :OPENING_BALANCE,");
            sql.append("    :SCHEDULE_PAYMENT,");
            sql.append("    :AMOUNT,");
            sql.append("    :INTEREST,");
            sql.append("    :EXTRA_PAYMENT,");
            sql.append("    :TOTAL_PAYMENT,");
            sql.append("    :CLOSING_BALANCE,");
            sql.append("    :CUMULATIVE_INTEREST,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO,");
            sql.append("    :COMPANY_NO )");

            db.update(sql.toString(), params);
            bankLoanDtl.SQL_STATE = KEY.SQL_UPDATE;

        } else if (bankLoanDtl.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("    UPDATE AC_BANKLOANDTL SET");
            sql.append("    BANKLOAN_NO = :BANKLOAN_NO,");
            sql.append("    PAYMENT_DATE = :PAYMENT_DATE,");
            sql.append("    OPENING_BALANCE = :OPENING_BALANCE,");
            sql.append("    SCHEDULE_PAYMENT = :SCHEDULE_PAYMENT,");
            sql.append("    AMOUNT = :AMOUNT,");
            sql.append("    INTEREST = :INTEREST,");
            sql.append("    EXTRA_PAYMENT = :EXTRA_PAYMENT,");
            sql.append("    TOTAL_PAYMENT = :TOTAL_PAYMENT,");
            sql.append("    CLOSING_BALANCE = :CLOSING_BALANCE,");
            sql.append("    CUMULATIVE_INTEREST = :CUMULATIVE_INTEREST,");
            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
           // sql.append("    SS_OG_NO = :SS_OG_NO,");
            //sql.append("    COMPANY_NO = :COMPANY_NO");
            sql.append("    WHERE LOANDTL_NO = :LOANDTL_NO");

            db.update(sql.toString(), params);

        } else if (bankLoanDtl.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append("    DELETE FROM AC_BANKLOANDTL WHERE LOANDTL_NO = :LOANDTL_NO");
            db.update(sql.toString(), params);
        }
        return bankLoanDtl;
    }

   

    @Override
    public void bankLoanDtlDelete(String bankLoanNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append("    DELETE FROM AC_BANKLOANDTL WHERE BANKLOAN_NO = :BANKLOAN_NO");
        parms.put("BANKLOAN_NO", bankLoanNo);
        db.update(sql.toString(), parms);

    }
    


}
