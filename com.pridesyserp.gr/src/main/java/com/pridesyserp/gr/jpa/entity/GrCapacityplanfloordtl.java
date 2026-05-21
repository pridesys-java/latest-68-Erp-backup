package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_CAPACITYPLANFLOORDTL")
public class GrCapacityplanfloordtl extends Model {

	@Id
	@Column(updatable = false)
	public Long CAPACITYPLANFLOORDTL_NO;

	@Column
	public Long CAPACITYPLAN_NO;

	@Column
	public Date CAPACITY_MONTH;

	@Column
	public Long FLOOR_NO;

	@Column
	public Long CAPACITY_MINUTE;

	@Column
	public Long SAM;

	@Column
	public Long MANPOWER;

	@Column
	public Long WORK_HOUR;

	@Column
	public Long WORKING_DAY;

	@Column
	public Long EFFICIENCY;

}
