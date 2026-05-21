
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_ORG")
public class SaOrganization extends Model {
   
    @Id
    @Column(updatable = false)
    public Long OG_NO;

    @Column
    public String OG_NAME;
    
    @Column
    public String OG_ALIAS;

    @Column
    public String OG_SLOGAN;

    @Column
    public String OG_WEBSITE;

    @Column
    public String OG_LOGO;

    
    @Column
    public String OG_ADDR1;
    
    @Column
    public String OG_EMAIL;

    @Column
    public String OG_FAX;

    @Column
    public String OG_TEL;

    @Column
    public String OG_DEVELOPER;

    
    @Column
    public String OG_ADDR2;
    
    
    @Column
    public String OG_COUNTRY;
    
    @Column
    public String REP_FOOTER1;
    
    @Column
    public String REP_FOOTER2;

    @Column
    public String REP_FOOTER_DEV;


    @Column
    public String OG_NAME_OTHERS;

    
    @Column
    public String OG_ALIAS_OTHERS;
    
    
    @Column
    public String OG_SLOGAN_OTHERS; 
    
    @Column
    public String OG_ADDR1_OTHERS;
    
    @Column
    public String OG_ADDR2_OTHERS;

    @Column
    public String OG_COUNTRY_OTHERS;

    @Column
    public String OG_TEL_OTHERS;

    @Column
    public String OG_FAX_OTHERS;

    
    @Column
    public String OG_EMAIL_OTHERS;
    
    
    @Column
    public String OG_WEBSITE_OTHERS;
   
    @Column
    public String OG_LOGO_OTHERS;

    @Column
    public Long BU_NO;

    @Column
    public Long ACTIVE_STAT;   
    
    @Column
    public String OG_LOGO_LINUX;
    
}
