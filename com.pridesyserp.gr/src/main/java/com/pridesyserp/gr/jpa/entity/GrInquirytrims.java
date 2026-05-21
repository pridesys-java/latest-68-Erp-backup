package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_INQUIRYTRIMS")
public class GrInquirytrims extends Model {

	@Id
	@Column(updatable = false)
	public Long INQUIRYTRIMS_NO;

	@Column
	public String INQUIRYTRIMS_ID;

	@Column
	public Long INQUIRY_NO;

	@Column
	public Long COSTHEAD_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public String USED_PLACE;

	@Column
	public Long ITEM_QTY;

	// #IMPORT_SECTION#
}
