package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_UTILIZATION_PLAN")
public class GrUtilizationPlan extends Model {

	@Id
	@Column(updatable = false)
	public Long UTILIZATIONPLAN_NO;

	@Column
	public Date UTILIZATIONPLAN_DATE;

	@Column
	public Double UTILIZATIONPLAN_QTY;

	@Column
	public Double BOOKINGITEM_NO;

}
