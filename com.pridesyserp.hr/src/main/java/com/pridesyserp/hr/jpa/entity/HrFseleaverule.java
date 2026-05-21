package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_FSELEAVERULE")
public class HrFseleaverule extends Model {

	@Id
	@Column(updatable = false)
	public Long FSELEAVERULE_NO;

	@Column
	public Long GET_PER;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long FS_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long LOOKUPDTL_NO;

}
