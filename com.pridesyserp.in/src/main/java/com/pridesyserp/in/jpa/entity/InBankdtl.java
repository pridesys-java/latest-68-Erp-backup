package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_BANKDTL")
public class InBankdtl extends Model {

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
	public Long SALES_ACC_NO;

	@Column
	public Long CHECK_BOOK;

	@Column
	public Long LC_ADVISING;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long RTGS_FLAG;

	@Column
	public Long EFT_ACC_FLG;
	
	@Transient
	public List<InSupplierBank> IN_SUPPLIERBANK;

}
