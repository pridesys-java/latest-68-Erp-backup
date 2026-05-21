package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_ORG_PRIV_USERS")
public class MkOrgPrivUsers extends Model {

	@Id
	@Column(updatable = false)
	public Long ORG_PRIV_USERS_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Date EFFECTIVE_FROM;

	@Column
	public Date EFFECTIVE_TO;

	@Column
	public Long ORG_PRIV_NO;

}
