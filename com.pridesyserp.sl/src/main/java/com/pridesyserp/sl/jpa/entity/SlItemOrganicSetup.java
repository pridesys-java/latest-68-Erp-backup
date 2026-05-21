package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_ITEM_ORGANIC_SETUP")
public class SlItemOrganicSetup extends Model {

	@Id
	@Column(updatable = false)
	public Long SETUP_NO;

	@Column
	public Long TARGERT_COMPANY_NO;

	@Column
	public String ORGANIC_TYPE;

	@Column
	public Long MENDATORY_FLAG;

	@Transient
	public String COMPANY_NAME;

}
