package com.pridesyserp.hr.jpa.entity;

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
@Table(name ="HR_LOAN_COLLECTION") 
public class HrLoanCollection extends Model{ 

	@Id
	@Column(updatable = false)
	public Long LOAN_COLLECTION_NO;

	@Column
	public String LOAN_COLLECTION_ID;

	@Column
	public Long EMP_NO;

	@Column
	public Long LOANADV_NO;

	@Column
	public String LOANADV_ID;

	@Column
	public Long COLLECTION_TYPE;

	@Column
	public Double COLLECTION_AMT;

	@Column
	public Long CHEQUE_NO;

	@Column
	public Date CHEQUE_DATE;

	@Column
	public String COLLECTION_DESCR;

	@Column
	public Date LOAN_COLLECTION_DATE;

	@Column
	public Double COLLECTION_INT_AMT;

	@Column
	public Double ADDED_PRINCIPAL_AMT;

	@Column
	public Long TRANSECTION_TYPE;

	@Column
	public String PAYORDER_ID;

	@Column
	public Double ADDED_DELAY_AMOUNT;

	@Column
	public Date DISBURSEMENT_DATE;

	@Column
	public Date PAYORDER_DATE;

	@Column
	public Long FORWARD_TO_PRL;

	@Column
	public Date PRL_DATE;

	@Column
	public Double REMAINING_INTEREST;

	
    //#IMPORT_SECTION#

} 
