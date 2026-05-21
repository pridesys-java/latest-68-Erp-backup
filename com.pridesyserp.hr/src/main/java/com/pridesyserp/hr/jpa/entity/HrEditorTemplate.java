package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_EDITOR_TEMPLATE")
public class HrEditorTemplate extends Model {

	@Id
	@Column(updatable = false)
	public Long EDITOR_TEMPLATE_NO;

	@Column
	public String EDITOR_TEMPLATE_ID;

	@Column
	public String TEMPLATE_NAME;

	@Column
	public Long SOURCE_NO;

	@Column
	public String DESCR;

	@Column
	public String SHARE_TYPE;

	@Column
	public String SELECTED_USERS;

	@Column
	public String TEMPLATE_BODY;

	@Column
	public Long ACTIVE_STAT;

}
