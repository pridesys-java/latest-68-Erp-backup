package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import java.util.Date; 
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="HR_PENSION_PAYMENT_ORDER") 
public class HrPensionPaymentOrder extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PPO_NO;

	@Column
	public String PPO_ID;

	@Column
	public Long EMP_NO;

	@Column
	public String PENSIONER;

	@Column
	public Long RELATIONSHIP_NO;

	@Column
	public Date DOB;

	@Column
	public Long RELIGION;

	@Column
	public String GENDER;

	@Column
	public String NID;

	@Column
	public String CONTACT_NO;

	@Column
	public String SALARY_BANK_ACC_NO;

	@Column
	public String SALARY_BANK_ACC_NAME;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Date END_DATE;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Long PENSION_PCT;

	@Column
	public Long PENSION_BASIC;

	@Column
	public Long CURRENT_BASIC;

	@Column
	public Long PEN_PAYROLL_CATEGORY_NO;

	@Column
	public String PENSIONER_TYPE;

	@Column
	public String PRESENT_ADDRESS;

	@Column
	public String PERMANENT_ADDRESS;

	@Column
	public Long PENSION_BANK_NO;

	@Column
	public Long PENSION_BANK_BRANCH_NO;

	@Column
	public Date LAST_SAL_DATE;
    
     	@Column
	public Long PENSION_EMP_NO;   
        
//        @Transient
//        public String BANK_ACC_NO;
      
//        @Transient
//        public String BANK_BRANCH_DISTRICT;
        
//        @Transient
//        public String BANK_CODE;
        
        @Transient
        public String BANK_NAME;
        
//        @Transient
//        public String BRANCH_CODE;
        
        @Transient
        public String BRANCH_NAME;
        
//        @Transient
//        public String COMPANY_NAME;
        
//        @Transient
//        public String GENDER_NAME;
        
//        @Transient
//        public String RELATIONSHIP;
                
//        @Transient
//        public Long RELIGION_NO;
        
//        @Transient
//        public String ROUTING_NO;
        
        @Transient
        public List<HrPensionRelative> HrPensionRelative;

	//#IMPORT_SECTION#

} 
