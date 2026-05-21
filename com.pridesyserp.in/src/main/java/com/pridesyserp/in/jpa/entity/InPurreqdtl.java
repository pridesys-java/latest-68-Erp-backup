package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PURREQDTL")
public class InPurreqdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long PREQDTL_NO;

	@Column
	public Long DIRECT_WO_FLAG;

	@Column
	public Long ALLOC_BUDGET_AMT;

	@Column
	public Long DEMANDYARNALLOT_NO;

	@Column
	public String ITEM_COLOR;

	@Column
	public String MODEL_INFO;

	@Column
	public Long BRAND_NO;

	@Column
	public String COL1;

	@Column
	public String COL2;

	@Column
	public String COL3;

	@Column
	public String COL4;

	@Column
	public String COL5;

	@Column
	public String COL6;

	@Column
	public String COL7;

	@Column
	public String COL8;

	@Column
	public String COL9;

	@Column
	public String COL10;

	@Column
	public Long ORIGIN_NO;

	@Column
	public Long LAST_SUPPLIER_NO;

	@Column
	public Long FABYARNDEMAND_NO;

	@Column
	public Long DEMAND_NO;

	@Column
	public Double GROUP_LAST_UNIT_PRICE;

	@Column
	public Long LAST_RCV_STORE_NO;

	@Column
	public String BUDGET_HEAD;

	@Column
	public Long PURGROUP_NO;

	@Column
	public Long PURGROUPED_QTY;

	@Column
	public Long PREQ_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public Double PREQ_QTY;

	@Column
	public Double APPROVED_QTY;

	@Column
	public Long APP_UOM_NO;

	@Column
	public Double UNIT_PRICE_APROX;

	@Column
	public String DESCRIPTION;

	@Column
	public String NOTE;

	@Column
	public String BRAND_MFG;

	@Column
	public Double STOCK_QTY;

	@Column
	public Long ACC_NO;

	@Column
	public Long QUARTER_NO;

	@Column
	public Long SOURCE_NO;

	@Column
	public Double UNIT_CONVERSION;

	@Column
	public Double GROUP_STOCK;

	@Column
	public Double LAST_UNIT_PRICE;

	@Column
	public Double LAST_PUR_QTY;

	@Column
	public Date LAST_PUR_DATE;

	@Column
	public Long ALLOCATION_NO;

	@Column
	public String AV_1;

	@Column
	public String AV_2;

	@Column
	public String AV_3;

	@Column
	public String AV_4;

	@Column
	public String AV_5;

	@Column
	public String AV_6;

	@Column
	public String AV_7;

	@Column
	public String AV_8;

	@Column
	public String AV_9;

	@Column
	public String AV_10;

	@Column
	public Long GROUP_NO;

	@Column
	public String LAST_PUR_CURRENCY;

	@Column
	public Double BUDGET_BALANCE;

	@Column
	public Long BUDGETHEAD_NO;

	@Transient
	public Long OLD_PREQDTL_NO;

	@Transient
	public Double APPROX_VALUE;

	@Transient
	public Double REQ_QTY;

	@Transient
	public Double TOTAL_AMOUNT;

	@Transient
	public Double VALUE;
	@Transient
	public String TITLE;

	@Transient
	public String ITEM_NAME;
	@Transient
	public String ITEM_ID;

	@Transient
	public String DESCR;

	@Transient
	public String SOURCE_TYPE;

}
