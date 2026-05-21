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
@Table(name = "GR_INQUIRYACTIVITY")
public class GrInquiryactivity extends Model {

	@Id
	@Column(updatable = false)
	public Long INQUIRYACTIVITY_NO;

	@Column
	public String INQUIRYACTIVITY_ID;

	@Column
	public Long INQUIRY_NO;

	@Column
	public String INQ_ACTIVITY;

	@Column
	public Date REMAINDER_DATE;

	@Column
	public Date REQUIRED_DATE;

	@Column
	public Date ACTUAL_DATE;

	@Column
	public Long STATUS;

	@Column
	public String REMARKS;

	@Column
	public Long INQUIRYACTIVITYGROUP_NO;

	@Column
	public Long SET_NOTIFICATION;

	@Column
	public Long SEND_SMS;

	@Column
	public Long SEND_MAIL;

	@Column
	public Long SEND_MESSEGE_BOX;

	@Column
	public Long SEND_TO_MERCHAN;

	@Transient
	public List<GrInquiryreminduser> GR_INQUIRYREMINDUSER;

}
