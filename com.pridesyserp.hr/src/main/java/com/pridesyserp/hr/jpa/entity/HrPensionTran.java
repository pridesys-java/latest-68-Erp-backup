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
@Table(name ="HR_PENSION_TRAN") 
public class HrPensionTran extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PENSION_TRAN_NO;

	@Column
	public String PENSION_TRAN_ID;

	@Column
	public Date TRAN_DATE;

	@Column
	public Long PENSION_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long CURR_BASIC;

	@Column
	public Long BASIC_PCT;

	@Column
	public Long BASIC_RATE;

	@Column
	public Long DISBURSEMENT_BASIC;

	@Column
	public Long MONTHLY_PENSION_AMT;

	@Column
	public Long INSTALLMENT_AMT_1;

	@Column
	public Long INSTALLMENT_AMT_2;

	@Column
	public Long SAL_AMT;

	@Column
	public Long EL_AMT;

	@Column
	public Long TOT_PRINCIPAL_AMT;

	@Column
	public Long TOT_INTEREST_AMT;

	@Column
	public Long NET_AMT;

	@Column
	public Long COL_13;

	@Column
	public Long COL_14;

	@Column
	public Long COL_15;

	@Column
	public Long PF_AMT;

	@Column
	public Long PENSION_ORDER_NO;

	@Column
	public Long PENSION_ORDERDTL_NO;

	@Column
	public Long PAYMENT_SUBMIT_FLAG;

	@Column
	public Long PAYMENT_FLAG;

	@Column
	public String PAYMENT_MEMO_NO;

	@Column
	public Date PAYMENT_MEMO_DATE;

	@Column
	public Date PAYMENT_SUBMIT_DATE;

	@Column
	public Long PAYMENT_SUBMIT_BY;

	@Column
	public Long PAYMENT_BY;

	@Column
	public Date PAYMENT_BY_DATE;
        
        @Transient
        public String BU_NAME;
        
        @Transient
        public String EMP_ID;
                
        @Transient
        public String EMP_NAME;
                        
        @Transient
        public String EMP_NAME_ID;
        
        @Transient
        public String JOB_TYPE;
        
        @Transient
        public Long JOB_TYPE_NO;
        
        @Transient
        public String JOBTITLE;
        
        @Transient
        public Date JOIN_DATE;
        
        @Transient
        public String PAID_DEPARTMENT;
                        
        @Transient
        public String PAID_DESIGNATION;
        
        @Transient
        public String PAID_EMP_NAME_ID;
        
        @Transient
        public Date SERVICE_END_DATE;
        
        @Transient
        public String SUBMIT_DEPARTMENT;
                
        @Transient
        public String SUBMIT_DESIGNATION;
                        
        @Transient
        public String SUBMIT_EMP_NAME_ID;
        
        

	@Transient
        public List<HrPensionTranLoanInfo> HrPensionTranLoanInfo;

    //#IMPORT_SECTION#

} 
