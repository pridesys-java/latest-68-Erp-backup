package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_INQUIRYDTL")
public class GrInquirydtl extends Model {

	@Id
	@Column(updatable = false)
	public Long INQUIRYDTL_NO;

	@Column
	public String INQUIRYDTL_ID;

	@Column
	public Long INQUIRY_NO;

	@Column
	public String COLOR;

	@Column
	public String GMT_SIZE;

	@Column
	public Long INQUIRY_QTY;

	@Column
	public String REMARKS;

	// #IMPORT_SECTION#
}
