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
@Table(name = "HR_FSPFRULE")
public class HrFspfrule extends Model {

	@Id
	@Column(updatable = false)
	public Long FSRULE_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long LOOKUPDTL_NO;

	@Column
	public Double PF_OWN_CONT_PER;

	@Column
	public Double PF_COMP_CONT_PER;

	@Column
	public Double PF_PROFIT_OWN_PER;

	@Column
	public Double PF_PROFIT_COMP_PER;

	@Column
	public Long FS_NO;

}
