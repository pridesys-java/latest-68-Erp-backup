package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_REQCUTTNG")
public class GrReqcutting extends Model {

	@Id
	@Column(updatable = false)
	public Long REQCUTTNG_NO;

	@Column
	public Long REQ_NO;

	@Column
	public Long CUT_NO;

}
