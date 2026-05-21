package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_SUPPOFFER_ADD_CHARGE")
public class InSuppofferAddCharge extends Model {

	@Id
	@Column(updatable = false)
	public Long SUPPOFFER_ADD_CHARGE_NO;

	@Column
	public Long SUPPOFFER_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long ADDITIONAL_CHARGE_NO;

	@Column
	public Long CHARGE_ID;

	@Column
	public Long ACC_NO;

	@Column
	public Long AMOUNT;

	@Column
	public String NOTE;

	@Column
	public String ADDITIONAL_CHARGE_PAYEE_FLAG;

}
