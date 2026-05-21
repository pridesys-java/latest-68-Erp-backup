package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_CUSTOMER")
public class SlCustomer extends Model {

    @Id
    @Column(updatable = false)
    public Long CUSTOMER_NO;

    @Column
    public String CUSTOMER_ID;

    @Column
    public Long CUSTTYPE_NO;

    @Column
    public Long EXTRA_CUT_PCT;

    @Column
    public String CUSTOMER_NAME;

    @Column
    public String DESCR;

    @Column
    public String ADDR1;

    @Column
    public String ADDR2;

    @Column
    public String MOBILE;

    @Column
    public String PHONE1;

    @Column
    public String PHONE2;

    @Column
    public String FAX;

    @Column
    public String E_MAIL;

    @Column
    public String WEB;

    @Column
    public String CONTACT_PERSON;

    @Column
    public String CP_JOBTITLE;

    @Column
    public String CP_PHONE;

    @Column
    public String REMARKS;

    @Column
    public Long FOREIGN_FLAG;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Long ACC_NO;

    @Column
    public String CREDIT_FLAG;

    @Column
    public Long CREDIT_LIMIT;

    @Column
    public Double OP_BAL;

    @Column
    public Date OP_DATE;

    @Column
    public Long DISCOUNT_ACC_NO;

    @Column
    public Long VAT_ACC_NO;

    @Column
    public Long SALES_ACC_NO;

    @Column
    public Long SALES_RET_ACC;

    @Column
    public Long AIT_ACC;

    @Column
    public Long OTHERS_ACC;

    @Column
    public Long COM_ACC;

    @Column
    public Long OTHERS_OFFSET_ACC;

    @Column
    public Long VAT_OFFSET_ACC;

    @Column
    public Long ROUND_DIFF_ACC_NO;

    @Column
    public String MOBILE2;

    @Column
    public String FAX2;

    @Column
    public String EMAIL2;

    @Column
    public String VAT_REG_NO;

    @Column
    public String TIN;

    @Column
    public Long SALES_ACCOUNT_EMP_NO;

    @Column
    public Long AREA_NO;

    @Column
    public Long COUNTRY_NO;

    @Column
    public Long REF_COMPANY_NO;

    @Column
    public Long PARENT_CUSTOMER_NO;

    @Column
    public Long DEFAULT_CUR_NO;

    @Column
    public String OLD_CUSTOMER_NO;

    @Column
    public String SHORT_NAME;

    @Column
    public Long ORIGIN_ID;

    @Column
    public Long VERSION_NO;

    @Column
    public Long BUSINESS_TYPE_NO;

    @Column
    public Long LOAN_LIMIT;

    @Column
    public String BUYER_CODE;

    @Column
    public Long CRM_CUSTOMER_NO;

    @Column
    public String MST_SIM_NO;

    @Column
    public String MST_SIM_NO2;

    @Column
    public Long ACC_HOLDER_NO;

    @Column
    public Long PROD_CAPACITY;

    @Column
    public Long USER_NO;

    @Column
    public Long ZONE_NO;

    @Column
    public Long BUYING_CASH_PCT;

    @Column
    public Long BUYING_LC_PCT;

    @Column
    public Long COMM_COST_PCT;

    @Column
    public Long PROD_COST_LINE_PCT;

    @Column
    public Long OUR_REF_GEN_OPT;

    @Column
    public Long CREDIT_DURATION;

    @Column
    public Long TOTAL_CREDIT_LIMIT;

    @Column
    public Long IF_ORDERBUDGET;

    @Column
    public Long INDUSTRY_TYPE_NO;

    @Column
    public String NLS_ADDR1;

    @Column
    public String NLS_CUSTOMER_NAME;

    @Column
    public Long IF_PO_FACT_STORE;

    @Column
    public Long EPZ;

    @Column
    public String SPECIAL_DISCOUNT_FLAG;

    @Column
    public Long REF_EMP_NO;

    @Column
    public Long BMS_FLAG;

    @Column
    public Long CORPORATE_COST_PCT;

    @Transient
    public List<GrBuyerseason> GR_BUYERSEASON;

    @Transient
    public List<GrNominatedsupplier> GR_NOMINATEDSUPPLIER;

    @Transient
    public List<GrBuyercolor> GR_BUYERCOLOR;

    @Transient
    public List<GrBuyercountry> GR_BUYERCOUNTRY;

    @Transient
    public List<GrBuyerdept> GR_BUYERDEPT;

    //#IMPORT_SECTION#
}
