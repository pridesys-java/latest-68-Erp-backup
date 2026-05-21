package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author Md. Meher Dewan on 18 Mar 2025
 */

@Entity
@Table(name = "IN_RECURR_REQDTL")
public class InRecurrReqdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long REQDTL_NO;

	@Column
	public Long REQ_NO;

	@Column
	public Long PERIOD_NO;

	@Column
	public Long BUDGET_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Long REQ_AMT;

	@Column
	public Long APPROVE_AMT;

	@Column
	public String DESCRIPTION;

	@Column
	public Long QUARTER_NO;

}
