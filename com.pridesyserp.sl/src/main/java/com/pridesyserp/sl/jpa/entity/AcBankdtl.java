package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "AC_BANKDTL")
public class AcBankdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long BANKDTL_NO;

	@Column
	public Long BANK_NO;

	@Column
	public Long ACC_NO;

	@Column
	public String BANK_ACC_NO;

	@Column
	public String BANK_ACC_TYPE;

	@Column
	public Double BANK_OPEN_BALANCE;

	@Column
	public Long SALES_ACC_NO;

	@Column
	public Long CHECK_BOOK;

	@Column
	public Long LC_ADVISING;

	@Column
	public Long SHORT_REAL_ACC_NO;

	@Column
	public Long ACCESS_REAL_ACC_NO;

	@Column
	public Long EXPORT_GROUP_COST_NO;

	@Column
	public Long IMPORT_GROUP_COST_NO;

	@Column
	public Long AC_COMPANY_NO;

	@Transient
	public String BANKDTL;

	@Transient
	public String SHORT_ACCOUNT;

	@Transient
	public String ACCESS_ACCOUNT;

}
