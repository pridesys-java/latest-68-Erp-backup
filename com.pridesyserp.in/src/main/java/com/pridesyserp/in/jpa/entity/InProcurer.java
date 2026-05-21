package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_PROCURER")
public class InProcurer extends Model {

	@Id
	@Column(updatable = false)
	public Long PROCURER_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public String ALL_ITEM_FLAG;

}
