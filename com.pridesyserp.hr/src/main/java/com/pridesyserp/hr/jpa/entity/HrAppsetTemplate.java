package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_APPSET_TEMPLATE")
public class HrAppsetTemplate extends Model {

	@Id
	@Column(updatable = false)
	public Long APPSET_TEMPLATE_NO;

	@Column
	public String APPSET_TEMPLATE_ID;

	@Column
	public Date EFFECT_DATE;

	@Column
	public String TEMPLATE_NAME;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long APP_PROCESSTYPE_NO;

	@Column
	public Long MENDATORY_FLAG;

	@Column
	public Long JOBTITLE_CLASS_NO;

	@Column
	public Long DEFAULT_FLAG;

	@Transient
	public List<HrAppsetTemplatedtl> HR_APPSET_TEMPLATEDTL;

}
