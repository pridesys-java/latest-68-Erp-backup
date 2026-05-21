package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_INQUIRYREMINDUSER")
public class GrInquiryreminduser extends Model {

	@Id
	@Column(updatable = false)
	public Long INQUIRYREMINDUSER_NO;

	@TableId
	@Column
	public String INQUIRYREMINDUSER_ID;

	@Column
	public Long INQUIRYACTIVITY_NO;

	@Column
	public Long USER_NO;

}
