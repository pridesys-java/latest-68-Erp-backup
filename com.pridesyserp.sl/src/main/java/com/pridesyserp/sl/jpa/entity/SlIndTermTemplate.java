package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_IND_TERM_TEMPLATE")
public class SlIndTermTemplate extends Model {

	@Id
	@Column(updatable = false)
	public Long TEMPLATE_NO;

	@Column
	public String TEMPLATE_NAME;

	@Column
	public Long ACTIVE_STATUS;

	@Transient
	public List<SlIndTermTemplatedtl> SL_IND_TERM_TEMPLATEDTL;

}
