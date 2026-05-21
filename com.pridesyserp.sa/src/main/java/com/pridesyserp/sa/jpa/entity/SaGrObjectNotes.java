package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_OBJECT_NOTES")
public class SaGrObjectNotes extends Model {

	@Id
	@Column(updatable = false)
	public Long ID;

	@Column
	public Long OBJECT_REF_ID;

	@Column
	public Long COMMENTS_REF_ID;

	@Column
	public Date COMMENTS_DATE;

	@Column
	public String COMMENTS;

	@Column
	public Long LOGIN_ID;

	@Column
	public Long COMMENTS_TYPE;

	@Column
	public Long PARENT_ID;

	@Column
	public Long CS_ACTION_ID;

	@Column
	public Long USER_NO;

}
