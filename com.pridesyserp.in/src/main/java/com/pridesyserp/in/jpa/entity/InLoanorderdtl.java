package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_LOANORDERDTL")
public class InLoanorderdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long LO_DTL_NO;

	@Column
	public Long LO_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public Long LREQDTL_NO;

	@Column
	public String DESCR;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Double QNTY;

	@Column
	public Double REQ_QNTY;

	@Column
	public Double RATE;

	@Column
	public Double LAST_PUR_QTY;

	@Column
	public Double LAST_UNIT_PRICE;

	@Column
	public Date LAST_PUR_DATE;

	@Column
	public Double STORE_STOCK;

	@Column
	public Double GROUP_STOCK;

}
