package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_LC_DUTY_COST")
public class InLcDutyCost extends Model {

	@Id
	@Column(updatable = false)
	public Long LC_DUTY_COST_NO;

	@Column
	public Long LC_COST_NO;

	@Column
	public Long INV_COSTCATEGORY_NO;

	@Column
	public Long AMOUNT;

}
