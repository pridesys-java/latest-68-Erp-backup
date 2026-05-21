package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_REQSTOREUSER")
public class InReqStoreuser extends Model {

	@Id
	@Column(updatable = false)
	public Long REQSTOREUSER_NO;

	@Column
	public Long LOC_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long EMP_NO;

}
