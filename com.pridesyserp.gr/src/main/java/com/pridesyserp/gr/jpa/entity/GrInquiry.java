package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_INQUIRY")
public class GrInquiry extends Model {

	@Id
	@Column(updatable = false)
	public Long INQUIRY_NO;

	@Column
	public String INQUIRY_ID;

	@Column
	public Date INQUIRY_DATE;

	@Column
	public Long BUYER_NO;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public String REMARKS;

	@Column
	public Long STATUS;

	@Transient
	public List<GrInquirydtl> GR_INQUIRYDTL;

	@Transient
	public List<GrInquirytrims> GR_INQUIRYTRIMS;

	@Transient
	public List<GrInquiryactivity> GR_INQUIRYACTIVITY;

}
