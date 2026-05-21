
package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sa.dao.SA1001Dao;
import com.pridesyserp.sa.dto.SaCompanyDto;
import com.pridesyserp.sa.jpa.entity.SaOrganization;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SA1001DaoOrcl implements SA1001Dao {
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SA1001DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
//    @Override
//    public boolean deleteByData(SaOrganization data){
//        Map<String,Object> params = new HashMap<>();
//        params.put("OG_NO", data.OG_NO);
//        params.put("COMPANY_NO", data.COMPANY_NO);
//        String sqlMst = "DELETE FROM SA_ORGANIZATION WHERE OG_NO=:OG_NO ";
//        try {
//        db.update(sqlMst, params);
//        } catch (Exception e){
//            return false;
//        }
//        return true;
//    };
    
    
    @Override
    public SaCompanyDto deleteByData(SaCompanyDto data){
        Map<String,Object> params = new HashMap<>();
        params.put("ORG_NO", data.ORG_NO);
        params.put("COMPANY_NO", data.COMPANY_NO);
        String sqldtl = "DELETE FROM SA_COMPANY WHERE COMPANY_NO=:COMPANY_NO AND OG_NO=:OG_NO";
        try {
        db.update(sqldtl, params);
        } catch (Exception e){
            return null;
        }
        return data;
    };
    
    @Override
    public SaCompanyDto saveSaCompany(SaCompanyDto data){
        Map<String,Object> params = new HashMap<>();
        Long companyNo = db.queryForObject("Select s_sa_company.nextval from dual ", params, Long.class);
        data.COMPANY_NO = companyNo; 
       params.put("COMPANY_NO" ,companyNo);
        params.put("COMPANY_ID" ,data.COMPANY_ID);
        params.put("COMPANY_NAME" ,data.COMPANY_NAME);
        params.put("COMPANY_ALIAS" ,data.COMPANY_ALIAS);
        params.put("COMPANY_SLOGAN" ,data.COMPANY_SLOGAN);
        params.put("COMPANY_ADDR1" ,data.COMPANY_ADDR1);
        params.put("COMPANY_ADDR2" ,data.COMPANY_ADDR2);
        params.put("COMPANY_COUNTRY" ,data.COMPANY_COUNTRY);
        params.put("COMPANY_TEL" ,data.COMPANY_TEL);
        params.put("COMPANY_FAX" ,data.COMPANY_FAX);
        params.put("COMPANY_EMAIL" ,data.COMPANY_EMAIL);
        params.put("COMPANY_WEBSITE" ,data.COMPANY_WEBSITE);
        params.put("COMPANY_LOGO" ,data.COMPANY_LOGO);
        params.put("COMPANY_NAME_OTHERS" ,data.COMPANY_NAME_OTHERS);
        params.put("COMPANY_ALIAS_OTHERS" ,data.COMPANY_ALIAS_OTHERS);
        params.put("COMPANY_SLOGAN_OTHERS" ,data.COMPANY_SLOGAN_OTHERS);
        params.put("COMPANY_ADDR1_OTHERS" ,data.COMPANY_ADDR1_OTHERS);
        params.put("COMPANY_ADDR2_OTHERS" ,data.COMPANY_ADDR2_OTHERS);
        params.put("COMPANY_COUNTRY_OTHERS" ,data.COMPANY_COUNTRY_OTHERS);
        params.put("COMPANY_TEL_OTHERS" ,data.COMPANY_TEL_OTHERS);
        params.put("COMPANY_FAX_OTHERS" ,data.COMPANY_FAX_OTHERS);
        params.put("COMPANY_EMAIL_OTHERS" ,data.COMPANY_EMAIL_OTHERS);
        params.put("COMPANY_WEBSITE_OTHERS" ,data.COMPANY_WEBSITE_OTHERS);
        params.put("COMPANY_LOGO_OTHERS" ,data.COMPANY_LOGO_OTHERS);
        params.put("COMPANY_DEVELOPER" ,data.COMPANY_DEVELOPER);
        params.put("REP_FOOTER1" ,data.REP_FOOTER1);
        params.put("REP_FOOTER2" ,data.REP_FOOTER2);
        params.put("REP_FOOTER_DEV" ,data.REP_FOOTER_DEV);
        params.put("ORG_NO" ,data.ORG_NO);
        params.put("ACTIVE_STAT" ,data.ACTIVE_STAT);
        params.put("SS_CREATOR" ,auth.getUserNo());
        params.put("SS_CREATED_ON" ,data.SS_CREATED_ON);
        params.put("COMPANY_USER_NAME" ,data.COMPANY_USER_NAME);
        params.put("COMPANY_PASSWORD" ,data.COMPANY_PASSWORD);
        params.put("COMPANY_TNS" ,data.COMPANY_TNS);
        params.put("SECURITY_FLAG" ,data.SECURITY_FLAG);
        params.put("SL_NO" ,data.SL_NO);
        params.put("COMPANY_NAME_BANGLA" ,data.COMPANY_NAME_BANGLA);
        params.put("TIN_NO" ,data.TIN_NO);
        params.put("VAT_REG_NO" ,data.VAT_REG_NO);
        params.put("SS_OG_NO" ,data.SS_OG_NO);
        params.put("GROUP_FLAG" ,data.GROUP_FLAG);
        params.put("REPORT_SL_NO" ,data.REPORT_SL_NO);
        params.put("COMPANY_ADD1_BANGLA" ,data.COMPANY_ADD1_BANGLA);
        params.put("COMPANY_ADD2_BANGLA" ,data.COMPANY_ADD2_BANGLA);
        params.put("ID_CARD_SIGN_EMP" ,data.ID_CARD_SIGN_EMP);
        params.put("ERP_IP_URL" ,data.ERP_IP_URL);
        params.put("CONFLICT_ELEMENT" ,data.CONFLICT_ELEMENT);
        params.put("ERC_NO" ,data.ERC_NO);
        params.put("ERC_DATE" ,data.ERC_DATE);
        params.put("IRC_NO" ,data.IRC_NO);
        params.put("COMPANY_ALIAS_BANGLA" ,data.COMPANY_ALIAS_BANGLA);
        params.put("COMPANY_LOGO_LINUX" ,data.COMPANY_LOGO_LINUX);
        params.put("ERP_IP_URL_LINUX" ,data.ERP_IP_URL_LINUX);
        params.put("CUSTOMER_NO_FOR_COMPANY" ,data.CUSTOMER_NO_FOR_COMPANY);
        params.put("LICENSE_NO" ,data.LICENSE_NO);
        params.put("BOND_NO" ,data.BOND_NO);
        params.put("DEFAULT_BA" ,data.DEFAULT_BA);
        params.put("COMPANY_LOGO_WEBURL" ,data.COMPANY_LOGO_WEBURL);
        params.put("EMP_ID_PREFIX" ,data.EMP_ID_PREFIX);
        params.put("EMP_ID_SEQ" ,data.EMP_ID_SEQ);
        params.put("SALARY_BANK_ACC" ,data.SALARY_BANK_ACC);
        params.put("SETTLEMENT_BY" ,data.SETTLEMENT_BY);
        params.put("LEAVE_APP_TO_EMP" ,data.LEAVE_APP_TO_EMP);
        params.put("MAX_BANK_TRNS_SALARY" ,data.MAX_BANK_TRNS_SALARY);
        params.put("BANK_STATEMENT_SIGNATORY" ,data.BANK_STATEMENT_SIGNATORY);
        params.put("SALARY_CURRENCY" ,data.SALARY_CURRENCY);
        params.put("DEMO_NAME" ,data.DEMO_NAME);
        params.put("DEMO_SLOGAN" ,data.DEMO_SLOGAN);
        params.put("COMPANY_NAME_ID_CARD" ,data.COMPANY_NAME_ID_CARD);
        params.put("EMERGENCY_CONTACT_ID_CARD" ,data.EMERGENCY_CONTACT_ID_CARD);
        params.put("PREMISES_NO" ,data.PREMISES_NO);
        params.put("ECONOMIC_ACTIVITY" ,data.ECONOMIC_ACTIVITY);
        params.put("COMPANY_NAME_BANGLA_UNI" ,data.COMPANY_NAME_BANGLA_UNI);
        params.put("COMPANY_ADD1_BANGLA_UNI" ,data.COMPANY_ADD1_BANGLA_UNI);
        params.put("COMPANY_ADD2_BANGLA_UNI" ,data.COMPANY_ADD2_BANGLA_UNI);
        params.put("COMPANY_ALIAS_BANGLA_UNI" ,data.COMPANY_ALIAS_BANGLA_UNI);
        params.put("SS_COMPANY_NO" ,companyNo);
        String sqldtl = " INSERT INTO BMS.SA_COMPANY ( " +
                        "   COMPANY_NO, COMPANY_ID, COMPANY_NAME,  " +
                        "   COMPANY_ALIAS, COMPANY_SLOGAN, COMPANY_ADDR1,  " +
                        "   COMPANY_ADDR2, COMPANY_COUNTRY, COMPANY_TEL,  " +
                        "   COMPANY_FAX, COMPANY_EMAIL, COMPANY_WEBSITE,  " +
                        "   COMPANY_LOGO, COMPANY_NAME_OTHERS, COMPANY_ALIAS_OTHERS,  " +
                        "   COMPANY_SLOGAN_OTHERS, COMPANY_ADDR1_OTHERS, COMPANY_ADDR2_OTHERS,  " +
                        "   COMPANY_COUNTRY_OTHERS, COMPANY_TEL_OTHERS, COMPANY_FAX_OTHERS,  " +
                        "   COMPANY_EMAIL_OTHERS, COMPANY_WEBSITE_OTHERS, COMPANY_LOGO_OTHERS,  " +
                        "   COMPANY_DEVELOPER, REP_FOOTER1, REP_FOOTER2,  " +
                        "   REP_FOOTER_DEV, ORG_NO, ACTIVE_STAT,  " +
                        "   SS_CREATOR, SS_CREATED_ON, SS_COMPANY_NO, COMPANY_USER_NAME,  " +
                        "   COMPANY_PASSWORD, COMPANY_TNS, SECURITY_FLAG,  " +
                        "   SL_NO, COMPANY_NAME_BANGLA, TIN_NO,  " +
                        "   VAT_REG_NO, SS_OG_NO, GROUP_FLAG,  " +
                        "   REPORT_SL_NO, COMPANY_ADD1_BANGLA, COMPANY_ADD2_BANGLA,  " +
                        "   ID_CARD_SIGN_EMP, ERP_IP_URL, CONFLICT_ELEMENT,  " +
                        "   ERC_NO, ERC_DATE, IRC_NO,  " +
                        "   COMPANY_ALIAS_BANGLA, COMPANY_LOGO_LINUX, ERP_IP_URL_LINUX,  " +
                        "   CUSTOMER_NO_FOR_COMPANY, LICENSE_NO, BOND_NO,  " +
                        "   DEFAULT_BA, COMPANY_LOGO_WEBURL, EMP_ID_PREFIX,  " +
                        "   EMP_ID_SEQ, SALARY_BANK_ACC, SETTLEMENT_BY,  " +
                        "   LEAVE_APP_TO_EMP, MAX_BANK_TRNS_SALARY, BANK_STATEMENT_SIGNATORY,  " +
                        "   SALARY_CURRENCY, DEMO_NAME, DEMO_SLOGAN,  " +
                        "   COMPANY_NAME_ID_CARD, EMERGENCY_CONTACT_ID_CARD, PREMISES_NO,  " +
                        "   ECONOMIC_ACTIVITY, COMPANY_NAME_BANGLA_UNI, COMPANY_ADD1_BANGLA_UNI,  " +
                        "   COMPANY_ADD2_BANGLA_UNI, COMPANY_ALIAS_BANGLA_UNI)  " +
                        "VALUES ( :COMPANY_NO  , " +
                        " :COMPANY_ID  , " +
                        " :COMPANY_NAME  , " +
                        " :COMPANY_ALIAS  , " +
                        " :COMPANY_SLOGAN  , " +
                        " :COMPANY_ADDR1  , " +
                        " :COMPANY_ADDR2  , " +
                        " :COMPANY_COUNTRY  , " +
                        " :COMPANY_TEL  , " +
                        " :COMPANY_FAX  , " +
                        " :COMPANY_EMAIL  , " +
                        " :COMPANY_WEBSITE  , " +
                        " :COMPANY_LOGO  , " +
                        " :COMPANY_NAME_OTHERS  , " +
                        " :COMPANY_ALIAS_OTHERS  , " +
                        " :COMPANY_SLOGAN_OTHERS  , " +
                        " :COMPANY_ADDR1_OTHERS  , " +
                        " :COMPANY_ADDR2_OTHERS  , " +
                        " :COMPANY_COUNTRY_OTHERS  , " +
                        " :COMPANY_TEL_OTHERS  , " +
                        " :COMPANY_FAX_OTHERS  , " +
                        " :COMPANY_EMAIL_OTHERS  , " +
                        " :COMPANY_WEBSITE_OTHERS  , " +
                        " :COMPANY_LOGO_OTHERS  , " +
                        " :COMPANY_DEVELOPER  , " +
                        " :REP_FOOTER1  , " +
                        " :REP_FOOTER2  , " +
                        " :REP_FOOTER_DEV  , " +
                        " :ORG_NO  , " +
                        " :ACTIVE_STAT  , " +
                        " :SS_CREATOR  , " +
                        " TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS') , " +
                        " :SS_COMPANY_NO  , " +
                        " :COMPANY_USER_NAME  , " +
                        " :COMPANY_PASSWORD  , " +
                        " :COMPANY_TNS  , " +
                        " :SECURITY_FLAG  , " +
                        " :SL_NO  , " +
                        " :COMPANY_NAME_BANGLA  , " +
                        " :TIN_NO  , " +
                        " :VAT_REG_NO  , " +
                        " :SS_OG_NO  , " +
                        " :GROUP_FLAG  , " +
                        " :REPORT_SL_NO  , " +
                        " :COMPANY_ADD1_BANGLA  , " +
                        " :COMPANY_ADD2_BANGLA  , " +
                        " :ID_CARD_SIGN_EMP  , " +
                        " :ERP_IP_URL  , " +
                        " :CONFLICT_ELEMENT  , " +
                        " :ERC_NO  , " +
                        " :ERC_DATE  , " +
                        " :IRC_NO  , " +
                        " :COMPANY_ALIAS_BANGLA  , " +
                        " :COMPANY_LOGO_LINUX  , " +
                        " :ERP_IP_URL_LINUX  , " +
                        " :CUSTOMER_NO_FOR_COMPANY  , " +
                        " :LICENSE_NO  , " +
                        " :BOND_NO  , " +
                        " :DEFAULT_BA  , " +
                        " :COMPANY_LOGO_WEBURL  , " +
                        " :EMP_ID_PREFIX  , " +
                        " :EMP_ID_SEQ  , " +
                        " :SALARY_BANK_ACC  , " +
                        " :SETTLEMENT_BY  , " +
                        " :LEAVE_APP_TO_EMP  , " +
                        " :MAX_BANK_TRNS_SALARY  , " +
                        " :BANK_STATEMENT_SIGNATORY  , " +
                        " :SALARY_CURRENCY  , " +
                        " :DEMO_NAME  , " +
                        " :DEMO_SLOGAN  , " +
                        " :COMPANY_NAME_ID_CARD  , " +
                        " :EMERGENCY_CONTACT_ID_CARD  , " +
                        " :PREMISES_NO  , " +
                        " :ECONOMIC_ACTIVITY  , " +
                        " :COMPANY_NAME_BANGLA_UNI  , " +
                        " :COMPANY_ADD1_BANGLA_UNI  , " +
                        " :COMPANY_ADD2_BANGLA_UNI  , " +
                        " :COMPANY_ALIAS_BANGLA_UNI   ) ";
        System.out.println("sqldtl="+sqldtl);
        db.update(sqldtl, params);
        return data;
    };
    
//    @Override
//    public boolean saveSaOrganization(SaOrganization data){
//        Map<String,Object> params = new HashMap<>();
//        
//        params.put("ACTIVE_STAT",data.ACTIVE_STAT);
//        params.put("OG_NO",data.OG_NO);
//        params.put("BU_NO",data.BU_NO);
//        params.put("SS_CREATOR",auth.getUserNo());
//        params.put("OG_NAME",data.OG_NAME);
//        String sqldtl = " INSERT INTO SA_ORGANIZATION (ACTIVE_STAT, OG_NO, SS_CREATOR, BU_NO, OG_NAME)"
//                + " VALUES (:ACTIVE_STAT, :OG_NO, :SS_CREATOR, :BU_NO, :OG_NAME) ";
//       
//        db.update(sqldtl, params);
//        return true;
//    };
    
    @Override
    public SaCompanyDto updateSaCompany(SaCompanyDto data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("COMPANY_NO" ,data.COMPANY_NO);
        params.put("COMPANY_ID" ,data.COMPANY_ID);
        params.put("COMPANY_NAME" ,data.COMPANY_NAME);
        params.put("COMPANY_ALIAS" ,data.COMPANY_ALIAS);
        params.put("COMPANY_SLOGAN" ,data.COMPANY_SLOGAN);
        params.put("COMPANY_ADDR1" ,data.COMPANY_ADDR1);
        params.put("COMPANY_ADDR2" ,data.COMPANY_ADDR2);
        params.put("COMPANY_COUNTRY" ,data.COMPANY_COUNTRY);
        params.put("COMPANY_TEL" ,data.COMPANY_TEL);
        params.put("COMPANY_FAX" ,data.COMPANY_FAX);
        params.put("COMPANY_EMAIL" ,data.COMPANY_EMAIL);
        params.put("COMPANY_WEBSITE" ,data.COMPANY_WEBSITE);
        params.put("COMPANY_LOGO" ,data.COMPANY_LOGO);
        params.put("COMPANY_NAME_OTHERS" ,data.COMPANY_NAME_OTHERS);
        params.put("COMPANY_ALIAS_OTHERS" ,data.COMPANY_ALIAS_OTHERS);
        params.put("COMPANY_SLOGAN_OTHERS" ,data.COMPANY_SLOGAN_OTHERS);
        params.put("COMPANY_ADDR1_OTHERS" ,data.COMPANY_ADDR1_OTHERS);
        params.put("COMPANY_ADDR2_OTHERS" ,data.COMPANY_ADDR2_OTHERS);
        params.put("COMPANY_COUNTRY_OTHERS" ,data.COMPANY_COUNTRY_OTHERS);
        params.put("COMPANY_TEL_OTHERS" ,data.COMPANY_TEL_OTHERS);
        params.put("COMPANY_FAX_OTHERS" ,data.COMPANY_FAX_OTHERS);
        params.put("COMPANY_EMAIL_OTHERS" ,data.COMPANY_EMAIL_OTHERS);
        params.put("COMPANY_WEBSITE_OTHERS" ,data.COMPANY_WEBSITE_OTHERS);
        params.put("COMPANY_LOGO_OTHERS" ,data.COMPANY_LOGO_OTHERS);
        params.put("COMPANY_DEVELOPER" ,data.COMPANY_DEVELOPER);
        params.put("REP_FOOTER1" ,data.REP_FOOTER1);
        params.put("REP_FOOTER2" ,data.REP_FOOTER2);
        params.put("REP_FOOTER_DEV" ,data.REP_FOOTER_DEV);
        params.put("ORG_NO" ,data.ORG_NO);
        params.put("ACTIVE_STAT" ,data.ACTIVE_STAT);
        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("SS_CREATOR" ,data.SS_CREATOR);
        params.put("SS_CREATED_ON" ,data.SS_CREATED_ON);
        params.put("COMPANY_USER_NAME" ,data.COMPANY_USER_NAME);
        params.put("COMPANY_PASSWORD" ,data.COMPANY_PASSWORD);
        params.put("COMPANY_TNS" ,data.COMPANY_TNS);
        params.put("SECURITY_FLAG" ,data.SECURITY_FLAG);
        params.put("SL_NO" ,data.SL_NO);
        params.put("COMPANY_NAME_BANGLA" ,data.COMPANY_NAME_BANGLA);
        params.put("TIN_NO" ,data.TIN_NO);
        params.put("VAT_REG_NO" ,data.VAT_REG_NO);
        params.put("SS_OG_NO" ,data.SS_OG_NO);
        params.put("GROUP_FLAG" ,data.GROUP_FLAG);
        params.put("REPORT_SL_NO" ,data.REPORT_SL_NO);
        params.put("COMPANY_ADD1_BANGLA" ,data.COMPANY_ADD1_BANGLA);
        params.put("COMPANY_ADD2_BANGLA" ,data.COMPANY_ADD2_BANGLA);
        params.put("ID_CARD_SIGN_EMP" ,data.ID_CARD_SIGN_EMP);
        params.put("ERP_IP_URL" ,data.ERP_IP_URL);
        params.put("CONFLICT_ELEMENT" ,data.CONFLICT_ELEMENT);
        params.put("ERC_NO" ,data.ERC_NO);
        params.put("ERC_DATE" ,data.ERC_DATE);
        params.put("IRC_NO" ,data.IRC_NO);
        params.put("COMPANY_ALIAS_BANGLA" ,data.COMPANY_ALIAS_BANGLA);
        params.put("COMPANY_LOGO_LINUX" ,data.COMPANY_LOGO_LINUX);
        params.put("ERP_IP_URL_LINUX" ,data.ERP_IP_URL_LINUX);
        params.put("CUSTOMER_NO_FOR_COMPANY" ,data.CUSTOMER_NO_FOR_COMPANY);
        params.put("LICENSE_NO" ,data.LICENSE_NO);
        params.put("BOND_NO" ,data.BOND_NO);
        params.put("DEFAULT_BA" ,data.DEFAULT_BA);
        params.put("COMPANY_LOGO_WEBURL" ,data.COMPANY_LOGO_WEBURL);
        params.put("EMP_ID_PREFIX" ,data.EMP_ID_PREFIX);
        params.put("EMP_ID_SEQ" ,data.EMP_ID_SEQ);
        params.put("SALARY_BANK_ACC" ,data.SALARY_BANK_ACC);
        params.put("SETTLEMENT_BY" ,data.SETTLEMENT_BY);
        params.put("LEAVE_APP_TO_EMP" ,data.LEAVE_APP_TO_EMP);
        params.put("MAX_BANK_TRNS_SALARY" ,data.MAX_BANK_TRNS_SALARY);
        params.put("BANK_STATEMENT_SIGNATORY" ,data.BANK_STATEMENT_SIGNATORY);
        params.put("SALARY_CURRENCY" ,data.SALARY_CURRENCY);
        params.put("DEMO_NAME" ,data.DEMO_NAME);
        params.put("DEMO_SLOGAN" ,data.DEMO_SLOGAN);
        params.put("COMPANY_NAME_ID_CARD" ,data.COMPANY_NAME_ID_CARD);
        params.put("EMERGENCY_CONTACT_ID_CARD" ,data.EMERGENCY_CONTACT_ID_CARD);
        params.put("PREMISES_NO" ,data.PREMISES_NO);
        params.put("ECONOMIC_ACTIVITY" ,data.ECONOMIC_ACTIVITY);
        params.put("COMPANY_NAME_BANGLA_UNI" ,data.COMPANY_NAME_BANGLA_UNI);
        params.put("COMPANY_ADD1_BANGLA_UNI" ,data.COMPANY_ADD1_BANGLA_UNI);
        params.put("COMPANY_ADD2_BANGLA_UNI" ,data.COMPANY_ADD2_BANGLA_UNI);
        params.put("COMPANY_ALIAS_BANGLA_UNI" ,data.COMPANY_ALIAS_BANGLA_UNI);
        params.put("SS_MODIFIER" ,data.SS_MODIFIER);
        StringBuilder sqldtl = new StringBuilder();
        sqldtl.append("UPDATE BMS.SA_COMPANY " +
                        " SET    COMPANY_ID                = :COMPANY_ID, " +
                        "       COMPANY_NAME              = :COMPANY_NAME, " +
                        "       COMPANY_ALIAS             = :COMPANY_ALIAS, " +
                        "       COMPANY_SLOGAN            = :COMPANY_SLOGAN, " +
                        "       COMPANY_ADDR1             = :COMPANY_ADDR1, " +
                        "       COMPANY_ADDR2             = :COMPANY_ADDR2, " +
                        "       COMPANY_COUNTRY           = :COMPANY_COUNTRY, " +
                        "       COMPANY_TEL               = :COMPANY_TEL, " +
                        "       COMPANY_FAX               = :COMPANY_FAX, " +
                        "       COMPANY_EMAIL             = :COMPANY_EMAIL, " +
                        "       COMPANY_WEBSITE           = :COMPANY_WEBSITE, " +
                        "       COMPANY_LOGO              = :COMPANY_LOGO, " +
                        "       COMPANY_NAME_OTHERS       = :COMPANY_NAME_OTHERS, " +
                        "       COMPANY_ALIAS_OTHERS      = :COMPANY_ALIAS_OTHERS, " +
                        "       COMPANY_SLOGAN_OTHERS     = :COMPANY_SLOGAN_OTHERS, " +
                        "       COMPANY_ADDR1_OTHERS      = :COMPANY_ADDR1_OTHERS, " +
                        "       COMPANY_ADDR2_OTHERS      = :COMPANY_ADDR2_OTHERS, " +
                        "       COMPANY_COUNTRY_OTHERS    = :COMPANY_COUNTRY_OTHERS, " +
                        "       COMPANY_TEL_OTHERS        = :COMPANY_TEL_OTHERS, " +
                        "       COMPANY_FAX_OTHERS        = :COMPANY_FAX_OTHERS, " +
                        "       COMPANY_EMAIL_OTHERS      = :COMPANY_EMAIL_OTHERS, " +
                        "       COMPANY_WEBSITE_OTHERS    = :COMPANY_WEBSITE_OTHERS, " +
                        "       COMPANY_LOGO_OTHERS       = :COMPANY_LOGO_OTHERS, " +
                        "       COMPANY_DEVELOPER         = :COMPANY_DEVELOPER, " +
                        "       REP_FOOTER1               = :REP_FOOTER1, " +
                        "       REP_FOOTER2               = :REP_FOOTER2, " +
                        "       REP_FOOTER_DEV            = :REP_FOOTER_DEV, " +
                        "       ORG_NO                    = :ORG_NO, " +
                        "       ACTIVE_STAT               = :ACTIVE_STAT, " +
                        "       SS_MODIFIER               = :SS_MODIFIER, " +
                        "       SS_MODIFIED_ON            = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS'), " +
                        "       COMPANY_USER_NAME         = :COMPANY_USER_NAME, " +
                        "       COMPANY_PASSWORD          = :COMPANY_PASSWORD, " +
                        "       COMPANY_TNS               = :COMPANY_TNS, " +
                        "       SECURITY_FLAG             = :SECURITY_FLAG, " +
                        "       SL_NO                     = :SL_NO, " +
                        "       COMPANY_NAME_BANGLA       = :COMPANY_NAME_BANGLA, " +
                        "       TIN_NO                    = :TIN_NO, " +
                        "       VAT_REG_NO                = :VAT_REG_NO, " +
                        "       SS_OG_NO                  = :SS_OG_NO, " +
                        "       GROUP_FLAG                = :GROUP_FLAG, " +
                        "       REPORT_SL_NO              = :REPORT_SL_NO, " +
                        "       COMPANY_ADD1_BANGLA       = :COMPANY_ADD1_BANGLA, " +
                        "       COMPANY_ADD2_BANGLA       = :COMPANY_ADD2_BANGLA, " +
                        "       ID_CARD_SIGN_EMP          = :ID_CARD_SIGN_EMP, " +
                        "       ERP_IP_URL                = :ERP_IP_URL, " +
                        "       CONFLICT_ELEMENT          = :CONFLICT_ELEMENT, " +
                        "       ERC_NO                    = :ERC_NO, " +
                        "       ERC_DATE                  = :ERC_DATE, " +
                        "       IRC_NO                    = :IRC_NO, " +
                        "       COMPANY_ALIAS_BANGLA      = :COMPANY_ALIAS_BANGLA, " +
                        "       COMPANY_LOGO_LINUX        = :COMPANY_LOGO_LINUX, " +
                        "       ERP_IP_URL_LINUX          = :ERP_IP_URL_LINUX, " +
                        "       CUSTOMER_NO_FOR_COMPANY   = :CUSTOMER_NO_FOR_COMPANY, " +
                        "       LICENSE_NO                = :LICENSE_NO, " +
                        "       BOND_NO                   = :BOND_NO, " +
                        "       DEFAULT_BA                = :DEFAULT_BA, " +
                        "       COMPANY_LOGO_WEBURL       = :COMPANY_LOGO_WEBURL, " +
                        "       EMP_ID_PREFIX             = :EMP_ID_PREFIX, " +
                        "       EMP_ID_SEQ                = :EMP_ID_SEQ, " +
                        "       SALARY_BANK_ACC           = :SALARY_BANK_ACC, " +
                        "       SETTLEMENT_BY             = :SETTLEMENT_BY, " +
                        "       LEAVE_APP_TO_EMP          = :LEAVE_APP_TO_EMP, " +
                        "       MAX_BANK_TRNS_SALARY      = :MAX_BANK_TRNS_SALARY, " +
                        "       BANK_STATEMENT_SIGNATORY  = :BANK_STATEMENT_SIGNATORY, " +
                        "       SALARY_CURRENCY           = :SALARY_CURRENCY, " +
                        "       DEMO_NAME                 = :DEMO_NAME, " +
                        "       DEMO_SLOGAN               = :DEMO_SLOGAN, " +
                        "       COMPANY_NAME_ID_CARD      = :COMPANY_NAME_ID_CARD, " +
                        "       EMERGENCY_CONTACT_ID_CARD = :EMERGENCY_CONTACT_ID_CARD, " +
                        "       PREMISES_NO               = :PREMISES_NO, " +
                        "       ECONOMIC_ACTIVITY         = :ECONOMIC_ACTIVITY, " +
                        "       COMPANY_NAME_BANGLA_UNI   = :COMPANY_NAME_BANGLA_UNI, " +
                        "       COMPANY_ADD1_BANGLA_UNI   = :COMPANY_ADD1_BANGLA_UNI, " +
                        "       COMPANY_ADD2_BANGLA_UNI   = :COMPANY_ADD2_BANGLA_UNI, " +
                        "       COMPANY_ALIAS_BANGLA_UNI  = :COMPANY_ALIAS_BANGLA_UNI " +
                        " WHERE  COMPANY_NO                = :COMPANY_NO " );
            db.update(sqldtl.toString(), params);
        return data;
    
    }
    
    
//    @Override
//    public boolean updateSaOrganization(SaOrganization data){
//        Map<String,Object> params = new HashMap<>();
//        
//        params.put("BU_NO",data.BU_NO);
//        params.put("OG_NO",data.OG_NO);
//        params.put("OG_ADDR1",data.OG_ADDR1);
//        params.put("SS_CREATOR",data.SS_CREATOR);
//        params.put("SS_MODIFIER" ,auth.getUserNo());
//        params.put("COMPANY_NO",data.COMPANY_NO);
//        params.put("OG_NAME",data.OG_NAME);
//        String sqldtl = " UPDATE SA_ORGANIZATION SET  "
//                + "         BU_NO=:BU_NO, "
//                + "         SS_CREATOR=:SS_CREATOR, "
//                + "         SS_MODIFIER=:SS_MODIFIER, "
//                + "         OG_ADDR1=:OG_ADDR1, "
//                + "         OG_NAME=:OG_NAME, "
//                + "       WHERE OG_NO=:OG_NO AND COMPANY_NO=:COMPANY_NO";
//            db.update(sqldtl, params);
//        return true;
//    
//    }

}
