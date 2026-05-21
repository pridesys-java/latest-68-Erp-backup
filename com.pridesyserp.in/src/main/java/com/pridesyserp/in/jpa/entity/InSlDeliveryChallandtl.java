package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_DELIVERY_CHALLANDTL")
public class InSlDeliveryChallandtl extends Model {

	@Id
	@Column(updatable = false)
	public Long CHALLANDTL_NO;

	@Column
	public Long CHALLAN_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long SALE_PRICE;

	@Column
	public Long UOM_NO;

	@Column
	public Long PROGRAM_NO;

	@Column
	public Long DISCOUNT_AMOUNT;

	@Column
	public Long DISCOUNT_PCT;

	@Column
	public String DESCR;

	@Column
	public Date EXP_DATE;

	@Column
	public Long CONTRACTDTL_NO;

	@Column
	public String UOM_NAME;

	@Column
	public String COLOR;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Long SO_DTL_NO;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public Long REF_CHALLANDTL_NO;

	@Column
	public Long RCV_QTY;

	@Column
	public Long CONDTL_NO;

	@Column
	public Long ISU_QTY;

	@Column
	public Long SO_PENDING_QTY;

	@Column
	public Long PROCESSTYPE_NO;

	@Column
	public Long OUR_REF_NO;

}
