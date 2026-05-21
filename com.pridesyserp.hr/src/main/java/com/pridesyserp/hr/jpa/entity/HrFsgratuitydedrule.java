package com.pridesyserp.hr.jpa.entity;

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
@Table(name = "HR_FSGRATUITYDEDRULE")
public class HrFsgratuitydedrule extends Model {

	@Id
	@Column(updatable = false)
	public Long GRATUITYDEDRULE_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Double MIN_AMT;

	@Column
	public Double PER;

	@Column
	public Double MAX_AMT;

	@Column
	public Long FS_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Double RANGE_FROM;

	@Column
	public Double RANGE_TO;

}
