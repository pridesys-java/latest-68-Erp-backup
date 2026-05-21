package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_CM_COSTING")
public class GrCmCosting extends Model {

	@Id
	@Column(updatable = false)
	public Long CM_COSTING_NO;

	@Column
	public Long OUR_REF_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Double SAM;

	@Column
	public Double PER_COST;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public Double CM_COST_DZ;

}
