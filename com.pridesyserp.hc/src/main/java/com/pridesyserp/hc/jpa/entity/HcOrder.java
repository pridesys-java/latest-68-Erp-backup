package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HC_ORDER")
public class HcOrder extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDER_NO;

	@Column
	public String ORDER_ID;

	@Column
	public Date ORDER_DATE;

	@Column
	public String ORDER_STATUS;

	@Column
	public Long BUYER_NO;

	@Column
	public Long PACK_NO;

	@Column
	public Long BU_NO;

	@Column
	public Date EXPIRY_DATE;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long PLAN_WEEK;

	@Column
	public Long BANKDTL_NO;

	@Column
	public Long TENOR_NO;

	@Column
	public Date LAST_SHIP_DATE;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public Long SALE_EMP_NO;

	@Column
	public String HS_CODE;

	@Column
	public Date DEL_DATE;

	@Column
	public Long ORDER_PAYMENT;

	@Column
	public String DESCR;

	@Column
	public Double CONTRACT_NO;

	@Column
	public String ORDER_TYPE;

	@Transient
	public List<HcOrderdtl> HC_ORDERDTL;

}
