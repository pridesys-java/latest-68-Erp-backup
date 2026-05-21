package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_PROJECTIONDTL")
public class HcProjectiondtl extends Model {

	@Id
	@Column(updatable = false)
	public Long PROJECTIONDTL_NO;

	@Column
	public Double ITEM_NO;

	@Column
	public Long PROJECT_QTY;

	@Column
	public Date OPD_DATE;

	@Column
	public Long OPD_WEEK;

	@Column
	public Date DEL_DATE;

	@Column
	public Long DEL_WEEK;

	@Column
	public Long PROJECTION_NO;

	@Column
	public String PO_NO;

}
