package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_STOREITEM")
public class InStoreitem extends Model {

	@Id
	@Column(updatable = false)
	public Long STOREITEM_NO;

	@Column
	public Long LOC_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long REORDER_DAYS;

	@Column
	public Long REORDER_LEVEL;

	@Column
	public Long MINIMUM_LEVEL;

	@Column
	public Long MAXIMUM_LEVEL;

	@Column
	public String INV_METHOD;

	@Column
	public Date OB_DATE;

	@Column
	public Double OB_QTY;

	@Column
	public Double OB_RATE;

	@Column
	public Double OB_TOTAL;

	@Column
	public Long ASSET_ACC_NO;

	@Column
	public Long SALES_ACC_NO;

	@Column
	public Long SALES_RET_ACC_NO;

	@Column
	public Long TRN_ACC_NO;

	@Column
	public Long ADJ_ACC_NO;

	@Column
	public Long COP_ACC_NO;

	@Column
	public Long DEFAULT_REQ_STORE;

	@Column
	public Long PUR_ACC_NO;

	@Column
	public Long PUR_RET_ACC_NO;

	@Column
	public Double LOAN_ACC_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long IMP_LC_OPEN_ACC_NO;

}
