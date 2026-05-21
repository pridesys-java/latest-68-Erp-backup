package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_CUSTOMERPRICE")
public class SlCustomerPrice extends Model {

	@Id
	@Column(updatable = false)
	public Long CUSTYPEPRICE_NO;

	@Column
	public Long SALES_TYPE_NO;

	@Column
	public Long QTY_FROM;

	@Column
	public Long QTY_TO;

	@Column
	public Date EFF_DATE_FROM;

	@Column
	public Date EFF_DATE_TO;

	@Column
	public Long VALUE_FROM;

	@Column
	public Long VALUE_TO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long TO_QNTY_DISC;

	@Column
	public String DISCOUNT_TYPE;

	@Column
	public Long DISCOUNT_AMOUNT;

	@Column
	public Long DISCOUNT_PERSCENT;

	@Column
	public Long INST_PRICE;

	@Column
	public Date EFF_DATE;

	@Column
	public Long AIT_PERSCENT;

	@Column
	public Long AIT_AMOUNT;

	@Column
	public Long VAT_PERSCENT;

	@Column
	public Long VAT_AMOUNT;

	@Column
	public Long LOAN_PRICE;

	@Column
	public Long EFF_QTY;

	@Transient
	public String ITEM_NAME;
	
	@Transient
	public String SALES_TYPE;
	
	

}
