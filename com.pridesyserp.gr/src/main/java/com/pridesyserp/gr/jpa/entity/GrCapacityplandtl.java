package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_CAPACITYPLANDTL")
public class GrCapacityplandtl extends Model {

	@Id
	@Column(updatable = false)
	public Long CAPACITYPLANDTL_NO;

	@Column
	public Date CAPACITY_MONTH;

	@Column
	public Long ACC_HOLDER_NO;

	@Column
	public Long ALLOCATION_CAPACITY;

	@Column
	public Long CAPACITYPLAN_NO;

}
