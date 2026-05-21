/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dto;

import com.pridesyserp.hr.jpa.entity.HrPensionIncrementSch;
import java.util.Date;
import java.util.List;
import javax.persistence.Transient;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public class HR1290Dto extends Model{
    
        //pension_payment_order_v
    
        public Long PPO_NO;

	
	public String PPO_ID;

	
	public Long EMP_NO;

	
	public String PENSIONER;

	
	public Long RELATIONSHIP_NO;

	
	public Date DOB;

	
	public Long RELIGION;

	
	public String GENDER;

	
	public String NID;

	
	public String CONTACT_NO;

	
	public String SALARY_BANK_ACC_NO;

	
	public String SALARY_BANK_ACC_NAME;

	
	public Date EFFECTIVE_DATE;

	
	public Date END_DATE;

	
	public Long ACTIVE_STAT;

	
	public Long PENSION_PCT;

	
	public Long PENSION_BASIC;

	
	public Long CURRENT_BASIC;

	
	public Long PEN_PAYROLL_CATEGORY_NO;

	
	public String PENSIONER_TYPE;

	
	public String PRESENT_ADDRESS;

	
	public String PERMANENT_ADDRESS;

	
	public Long PENSION_BANK_NO;

	
	public Long PENSION_BANK_BRANCH_NO;

	
	public Date LAST_SAL_DATE;
    
     	
	public Long PENSION_EMP_NO;   
        
        
        public String BANK_ACC_NO;
        
        
        public String BANK_BRANCH_DISTRICT;
        
        
        public String BANK_CODE;
        
        
        public String BANK_NAME;
        
        
        public String BRANCH_CODE;
        
        
        public String BRANCH_NAME;
        
        
        public String COMPANY_NAME;
        
        
        public String GENDER_NAME;
        
        
        public String RELATIONSHIP;
                
        
        public Long RELIGION_NO;
        
        
        public String ROUTING_NO;
        
       //pension_Increment
        
        public Long PENSION_INCREMENT_NO;

   
        public Date INCREMENT_DATE;


        public String INCREMENT_TYPE;


        //public Long PPO_NO;


        public Long NEW_BASIC;


        public Long OLD_GROSS;


        public Long NEW_GROSS;


        public Long INCR_AMT;


        public String INCR_ON;


        public Long INCR_PER;


        public Long PENSION_PAYROLL_NO;


        //public Long PEN_PAYROLL_CATEGORY_NO;


        public String REMARKS;
        
        
        //procedure
        
        public String P_OUT_MSG;


        public String P_OUT_CODE;


        public Long P_PENSION_INCREMENT_NO;


        public Long P_PPO_NO;


        public String P_INCREMENT_TYPE;


        public String P_INCREMENT_DATE;


        public String P_PCTON;
        
        
        public Long P_PCT;


        public Long P_FIXED_AMT;


        public Long P_CURR_BASIC;


        public String P_INCREMENT_REMARKS;
 
        
    @Transient
    public List<HrPensionIncrementSch> HrPensionIncrementSch;  
        
        
    
}
