package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_NATURE")
public class MkNature extends Model {

	@Id
	@Column(updatable = false)
	public Long NATURE_NO;

	@Column
	public String NATURE_NAME;

	@Column
	public Long BUSINESS_TYPE;

}
