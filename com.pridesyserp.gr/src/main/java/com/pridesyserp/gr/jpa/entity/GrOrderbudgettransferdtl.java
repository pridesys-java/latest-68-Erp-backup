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
@Table(name ="GR_ORDERBUDGETTRANSFERDTL") 
public class GrOrderbudgettransferdtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETTRANSFERDTL_NO;

	@Column
	public Long ORDERBUDGETTRANSFER_NO;

	@Column
	public Long ORDERBUDGETDTL_FROM;

	@Column
	public Long ORDERBUDGETDTL_TO;

	@Column
	public Double TRANSFER_AMT;

	@Column
	public Double BUDGET_AMOUNT_FROM;

	@Column
	public Double BUDGET_VALUE_FROM;

	@Column
	public Double BUDGET_AMOUNT_TO;

	@Column
	public Double BUDGET_VALUE_TO;

	//#IMPORT_SECTION#
} 
