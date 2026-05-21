
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_COMPANY")
public class SaCompany {
    
    @Transient
    public Long SQL_STATE = 0L;
    
    @Column
    public Long SS_CREATOR;
    
    @Column
    public String SS_CREATED_ON;
    
    @Column
    public Long SS_MODIFIER;
    
    @Column
    public String SS_MODIFIED_ON;
    
    @Column
    public Long SS_OG_NO;
    
    @Id
    @Column
    public Long COMPANY_NO;
    
    @Column
    public String SS_UPLOADED_ON;
    
    @Column
    public Long SS_IS_DELETED;
    
    @Column
    public Long SS_IS_UPLOADED;
    
    @Column
    public String COMPANY_ID;
    
    @Column
    public String COMPANY_NAME;

    @Column
    public String COMPANY_ALIAS;

    @Column
    public String COMPANY_SLOGAN;

    @Column
    public String COMPANY_ADDR1;

    
    @Column
    public String COMPANY_ADDR2;
    
    @Column
    public String COMPANY_COUNTRY;

    @Column
    public String COMPANY_TEL;

    @Column
    public String COMPANY_FAX;

    @Column
    public String COMPANY_EMAIL;

    
    @Column
    public String COMPANY_WEBSITE;
    
    
    @Column
    public String COMPANY_LOGO;
    
    @Column
    public String COMPANY_NAME_OTHERS;
    
    @Column
    public String COMPANY_ALIAS_OTHERS;

    @Column
    public String COMPANY_SLOGAN_OTHERS;


    @Column
    public String COMPANY_ADDR1_OTHERS;

    
    @Column
    public String COMPANY_ADDR2_OTHERS;
    
    
    @Column
    public String COMPANY_COUNTRY_OTHERS; 
    
    @Column
    public String COMPANY_TEL_OTHERS;
    
    @Column
    public String COMPANY_FAX_OTHERS;

    @Column
    public String COMPANY_EMAIL_OTHERS;

    @Column
    public String COMPANY_WEBSITE_OTHERS;
    
    @Column
    public String COMPANY_LOGO_OTHERS;
    
    @Column
    public String COMPANY_DEVELOPER;
    
    @Column
    public String REP_FOOTER1;

    @Column
    public String REP_FOOTER2;


    @Column
    public String REP_FOOTER_DEV;

    
    @Column
    public Long ORG_NO;
    
    
    @Column
    public Long ACTIVE_STAT; 
    
    @Column
    public String COMPANY_USER_NAME;
    
    @Column
    public String COMPANY_PASSWORD;

    @Column
    public String COMPANY_TNS;

    @Column
    public Long SECURITY_FLAG;
    
    @Column
    public Long SL_NO;
    
    @Column
    public String COMPANY_NAME_BANGLA;

    
    @Column
    public Long TIN_NO;
    
    
    @Column
    public String VAT_REG_NO; 
    
    @Column
    public Long GROUP_FLAG;
    
    @Column
    public Long REPORT_SL_NO;

    @Column
    public String COMPANY_ADD2_BANGLA;

    @Column
    public String COMPANY_ADD1_BANGLA;
    
    @Column
    public Long ID_CARD_SIGN_EMP;
    
    @Column
    public String ERP_IP_URL;
    
    @Column
    public String CONFLICT_ELEMENT;

    @Column
    public String ERC_NO;


    @Column
    public Date ERC_DATE;

    
    @Column
    public String IRC_NO;
    
    
    @Column
    public String COMPANY_ALIAS_BANGLA; 
    
    @Column
    public String COMPANY_LOGO_LINUX;
    
    @Column
    public String ERP_IP_URL_LINUX;

    @Column
    public Long CUSTOMER_NO_FOR_COMPANY;
    
    @Column
    public String LICENSE_NO; 
    
    @Column
    public String BOND_NO;
    
    @Column
    public Long SALARY_BANK_ACC;

    @Column
    public Long DEFAULT_BA;
    
}
