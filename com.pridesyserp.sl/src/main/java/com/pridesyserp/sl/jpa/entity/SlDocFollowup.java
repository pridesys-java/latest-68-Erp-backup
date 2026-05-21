package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_DOC_FOLLOWUP")
public class SlDocFollowup extends Model {

	@Id
	@Column(updatable = false)
	public Long DOC_FOLLOWUP_NO;

	@Column
	public Long SL;

	@Column
	public Long DOC_NO;

	@Column
	public String COMMENTS;

	@Column
	public Date COMMENTS_DATE;

	@Column
	public Long FOLLOWUP_BY;

	@Column
	public Long FOLLOWUP_TYPE;

	@Column
	public String DISCREPANCY;

}
