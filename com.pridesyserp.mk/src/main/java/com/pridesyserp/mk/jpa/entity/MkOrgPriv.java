package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "MK_ORG_PRIV")
public class MkOrgPriv extends Model {

	@Id
	@Column(updatable = false)
	public Long ORG_PRIV_NO;

	@Column
	public String ORG_TYPE;

	@Column
	public Long INDUSTRY_NO;

	@Column
	public Long CAT_NO;

	@Transient
	public List<MkOrgPrivUsers> MK_ORG_PRIV_USERS;

}
