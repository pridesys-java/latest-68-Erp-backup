package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_PROJECTSPARTICIPATOR")
public class MkProjectsparticipator extends Model {

	@Id
	@Column(updatable = false)
	public Long PROJECTSPARTICIPATOR_NO;

	@Column
	public Long PROJ_NO;

	@Column
	public Long SL_NO;

	@Column
	public String PARTICIPATOR_DESC;

}
