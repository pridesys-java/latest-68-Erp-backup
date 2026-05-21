package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_DHUCUTTABLE")
public class GrDhucuttable extends Model {

	@Id
	@Column(updatable = false)
	public Long DHUCUTTABLE_NO;

	@Column
	public Long DHUUSER_NO;

	@Column
	public Long CUTTINGTABLE_NO;

	@Column
	public Long DHUFLOOR_NO;

}
