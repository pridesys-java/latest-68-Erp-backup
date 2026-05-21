package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_OPERDTL")
public class PrOperdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long OPERDTL_NO;

	@Column
	public Long OPER_NO;

	@Column
	public String DESCR;

	@Column
	public Long RATE;

	@Column
	public Long ITEM_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Long COST_NO;

	@Column
	public Long SL_NO;

	@Column
	public Long ROUTING_PROCESS_NO;

}
