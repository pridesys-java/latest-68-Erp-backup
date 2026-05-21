package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_SUPP_OPEN_BAL")
public class InSuppOpenBal extends Model {

	@Id
	@Column(updatable = false)
	public Long SUPP_OP_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Date OP_DATE;

	@Column
	public Long BU_NO;

	@Column
	public Long COST_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Double DR;

	@Column
	public Double CR;

	@Transient
	public String BU_NAME;

	@Transient
	public String COST_NAME;

	@Transient
	public String DR_CR;

}
