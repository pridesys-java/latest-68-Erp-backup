package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_BULLETINTEMPLATE")
public class GrBulletintemplate extends Model {

	@Id
	@Column(updatable = false)
	public Long BULLETINTEMPLATE_NO;

	@Column
	public String BULLETINTEMPLATE_NAME;

	@Column
	public String TOP_BOTTOM;

	@Column
	public Long PROCESS_NO;

	@Transient
	public List<GrBulletintemplatedtl> GR_BULLETINTEMPLATEDTL;

}
