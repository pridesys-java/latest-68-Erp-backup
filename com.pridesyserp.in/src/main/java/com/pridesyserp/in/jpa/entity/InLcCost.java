package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_LC_COST")
public class InLcCost extends Model {

	@Id
	@Column(updatable = false)
	public Long LC_COST_NO;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public Date LAST_UPDATE_DATE;

	@Column
	public Long GROSS_MARGIN;

	@Column
	public Long PREVIOUS_PL_BALANCE;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Long APPROVE_BY;

	@Column
	public Long CUR_NO;

	@Column
	public Long INCO_TERMS_NO;

	@Column
	public Long BILL_NO;

	@Column
	public Long INV_VALUE;

	@Column
	public Long BU_NO;
	
	@Transient
    public List<InLcCostdtl> IN_LC_COSTDTL;
	
	@Transient
    public List<InLcInvCost> IN_LC_INV_COST;
	
	@Transient
    public List<InLcDutyCost> IN_LC_DUTY_COST;

}
