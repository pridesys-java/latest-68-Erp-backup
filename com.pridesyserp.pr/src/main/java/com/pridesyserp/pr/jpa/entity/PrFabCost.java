package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.*;
import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "PR_FAB_COST")
public class PrFabCost extends Model {

	@Id
	@Column(updatable = false)
	public Long FAB_COST_NO;

	@Column
	public String FAB_COST_ID;

	@Column
	public Date COST_DATE;

	@Column
	public Long COSTING_REQ_NO;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long MARKETING_EMP_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Double WEAVING_COST;

	@Column
	public Double TOTAL_ACTUAL_COST;

	@Column
	public Double PROFIT_LOSS_SALES_PCT;

	@Column
	public Double PROFIT_LOSS_SALES_AMT;

	@Column
	public Double SALES_PRICE;

	@Column
	public Double BUYING_COMM_PCT;

	@Column
	public Double BUYING_COMM_AMT;

	@Column
	public Double NET_SALES_PRICE;

	@Column
	public Double STATUS_NO;

	@Column
	public Double NEXT_STATUS_NO;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public String APPROVE_STATUS;

	@Transient
	public List<PrFabCostdtl> PR_FAB_COSTDTL;

	@Transient
	public List<PrFabRawitem> PR_FAB_RAWITEM;
}
