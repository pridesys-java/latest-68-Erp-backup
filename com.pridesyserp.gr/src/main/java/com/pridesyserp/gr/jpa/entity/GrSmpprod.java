package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_SMPPROD")
public class GrSmpprod extends Model {

	@Id
	@Column(updatable = false)
	public Long SMPPROD_NO;

	@Column
	public Date PROD_DATE;

	@Column
	public Long SMP_NO;

	@Column
	public Double PROD_QTY;

	@Column
	public Long MANPOWER;

	@Column
	public Double WORK_MANHOUR;

	@Column
	public String REMARKS;

	@Column
	public Long SMPSTYLE_NO;

}
