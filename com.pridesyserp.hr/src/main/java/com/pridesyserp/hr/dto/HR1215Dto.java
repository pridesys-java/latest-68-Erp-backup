/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dto;

import java.util.Date;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public class HR1215Dto extends Model{
    
    	public Long PENSION_PAYROLL_NO;

	public Date EFFECTIVE_DATE;

	public Long PPO_NO;

	public Long EMP_NO;

	public Long PENSION_BASIC;

	public Long GROSS;

	public Long PEN_PAYROLL_CATEGORY_NO;

	public Long PENSION_INCREMENT_NO;
        
        public String P_OUT_MSG;
        
        public String P_OUT_CODE;
        
//        public Long P_PAYROLL; = P_SATUS_NO
        
        public Long P_STATUS_NO;
        
//        public Long P_PPO_NO; = PPO_NO
        
//        public Long P_PEN_PAYROLL_CATEGORY_NO; = PEN_PAYROLL_CATEGORY_NO
        
        public Long P_CREATE_PAYROLL = 0L;
        
        public Date P_PAYROLL_DATE;
        
        public Long P_ELEMENT_NO; //Used for Multiple Modify
        
        public Long P_AMT; //Used for Multiple Modify
        
        public Long P_PCT; //Used for Multiple Modify
        
        public String P_PCTON; //Used for Multiple Modify
        
        public Long P_MAX_AMT; //Used for Multiple Modify
        
        public Long P_MIN_AMT; //Used for Multiple Modify
  
}
