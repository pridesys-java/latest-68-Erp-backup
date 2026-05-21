package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PITERM_TEMPLATE")
public class InPitermTemplate extends Model {

	@Id
	@Column(updatable = false)
	public Long TEMPLATE_NO;

	@Column
	public String TEMPLATE_NAME;

	@Column
	public Long ACTIVE_STATUS;
	
	@Transient
	public List<InPitermTemplatedtl> IN_PITERM_TEMPLATEDTL;

}
