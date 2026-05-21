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
@Table(name ="HR_PRL_TRAN") 
public class HrPrlTran extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PRL_TRAN_NO;

	@Column
	public Date TRAN_DATE;

	@Column
	public Long PRL_APP_NO;

	@Column
	public Long PRL_FOR;

	@Column
	public Date PRL_DATE;

	@Column
	public Long PRL_BY;

	@Column
	public String REMARKS;

	@Column
	public Long EL_AMT;

	@Column
	public Long EL_OPEN_DAY;

	@Column
	public Long EL_EARN_DAY;

	@Column
	public Long EL_ENJOY_DAY;

	@Column
	public Long EL_CLOSE_DAY;

	@Column
	public Long EL_BALANCE_DAY;

	@Column
	public Long EL_PRL_DED_DAY;

	@Column
	public Long EL_PER_DAY_BASIC;

	@Column
	public Long PF_AMT;

	@Column
	public Long PF_PERIOD_NO;

	@Column
	public Long PF_CLOSING_PRINCIPAL;

	@Column
	public Long PF_CLOSING_INTEREST;

	@Column
	public Long PF_OPENING_PRINCIPAL;

	@Column
	public Long PF_FUND_AMT;

	@Column
	public Long PF_COLLECTION_AMT;

	@Column
	public Long PF_PAID_PRINCIPAL;

	@Column
	public Long PF_OPENING_INTEREST;

	@Column
	public Long PF_LOAN_AMT;

	@Column
	public Long PF_INTEREST;

	@Column
	public Long PF_PAID_INTEREST;

	@Column
	public Long EL_AMT_PAID;

	@Column
	public Long PF_AMT_PAID;

	@Column
	public Long EL_PAID_FLAG;

	@Column
	public Long PF_PAID_FLAG;

	@Column
	public Long PRL_ORDER_NO;

	@Column
	public Long PRL_ORDERDTL_NO;

	
    //#IMPORT_SECTION#

} 
