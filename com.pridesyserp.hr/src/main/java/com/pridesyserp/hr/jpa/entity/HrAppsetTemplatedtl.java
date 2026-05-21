package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_APPSET_TEMPLATEDTL")
public class HrAppsetTemplatedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long APPSET_TEMPLATEDTL_NO;

	@Column
	public Long APPSET_TEMPLATE_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long STATUS_NO;

	@Column
	public Long SIGNATURE_SERIAL;

	@Column
	public String SIGNATURE_HEAD;

	@Column
	public String TASK_NAME;

	@Column
	public Long MEMBER_TYPE;

	@Column
	public Long MENDATORY_FLAG;

	@Column
	public String BU_NAME;

	@Column
	public String JOBTITLE;

	@Column
	public Long RP_FLAG;

}
