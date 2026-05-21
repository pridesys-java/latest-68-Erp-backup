package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_EMP_INTERNAL")
public class SaEmpInternal extends Model {

    @Id
    @Column(updatable = false)
    public Long INT_EMP_NO;

   // @TableId
    @Column
    public String INT_EMP_ID;

    @Column
    public String CARD_NO;

    @Column
    public String INT_SALUTATION;

    @Column
    public String INT_FNAME;

    @Column
    public String INT_LNAME;

    @Column
    public String NLS_FNAME;

    @Column
    public String NLS_LNAME;

    @Column
    public Long INT_JOBTITLE_NO;

    @Column
    public Long INT_BU_NO;

    @Column
    public Long INT_ORG_NO;

    @Column
    public Long EMP_TYPE;

    @Column
    public Long HR_TYPE;

    @Column
    public Long JOB_TYPE;

    @Column
    public String GENDER;

    @Column
    public String EMAIL_PERSONAL;

    @Column
    public String EMAIL_OFFICIAL;

    @Column
    public String PHONE_HOME;

    @Column
    public String PHONE_MOBILE;

    @Column
    public String PHONE_OFFICE;

    @Column
    public String FAX_NO;

    @Column
    public String PREFERRED_PHONE;

    @Column
    public String PE_CARE_OF_ADDR;

    @Column
    public String PE_ADDR1;

    @Column
    public String PE_ADDR2;

    @Column
    public String PE_ADDR3;

    @Column
    public String PE_ADDR_POST;

    @Column
    public Long PE_ADDR_DIST;

    @Column
    public Long PE_ADDR_COUNTRY;

    @Column
    public String PR_CARE_OF_ADDR;

    @Column
    public String PR_ADDR1;

    @Column
    public String PR_ADDR2;

    @Column
    public String PR_ADDR3;

    @Column
    public String PR_ADDR_POST;

    @Column
    public Long PR_ADDR_DIST;

    @Column
    public Long PR_ADDR_COUNTRY;

    @Column
    public String PREFERED_ADDR;

    @Column
    public Date DOB;

    @Column
    public String M_STATUS;

    @Column
    public String PLACE_OF_BIRTH;

    @Column
    public Long BLOOD_GRP;

    @Column
    public Long RELIGION;

    @Column
    public String PASSPORT_NO;

    @Column
    public String DRIVINGLC_NO;

    @Column
    public String TIN_NO;

    @Column
    public String ATTACH_FILE_NAME;

    @Column
    public String FILE_EXT;

    @Column
    public Long FILE_SIZE;

    @Column
    public Long ATTACH_FILE_NO;

    @Column
    public String FATHER_NAME;

    @Column
    public String MOTHER_NAME;

    @Column
    public String SPOUSE_NAME;

    @Column
    public String NATIONALITY;

    @Column
    public Long CHILDREN_NUMBER;

    @Column
    public String CONTRACT_PERSON_NAME;

    @Column
    public String CONTRACT_RELATION;

    @Column
    public String CONTRACT_PHONE;

    @Column
    public String CONTRACT_MOBILE;

    @Column
    public String CONTRACT_EMAIL;

    @Column
    public Long AUTO_REFRESH_PENDING_JOB;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Date JOIN_DATE;

    @Column
    public String USER_TYPE;

    @Column
    public String SMS_MOBILE_NO;

    @Column
    public String SYSTEM_EMAIL_ID;

    @Column
    public String IP_ADDRESS;

    @Column
    public String PROD_SMS;

    @Column
    public String FCM;

    @Column
    public String FCM_TOKEN;

    @Transient
    public String PASSWORD;

    @Transient
    public String USER_NAME;

    @Transient
    public List<SaUser> DTL_LIST;

    @Transient
    public String HR_TYPE_NAME;

    @Transient
    public String BU_NAME;

    @Transient
    public String COMPANY_NAME;

    @Transient
    public String RELIGION_NAME;

    @Transient
    public String BLOOD_GROUP_NAME;

    @Transient
    public String PE_DISTRICT_NAME;

    @Transient
    public String PR_DISTRICT_NAME;

    @Transient
    public String PE_COUNTRY_NAME;
    
    
}
