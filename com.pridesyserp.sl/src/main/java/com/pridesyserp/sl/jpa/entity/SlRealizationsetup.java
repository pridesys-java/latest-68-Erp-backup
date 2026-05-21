package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_REALIZATIONSETUP")
public class SlRealizationsetup extends Model {

	@Id
	@Column(updatable = false)
	public Long REALIZATIONSETUP_NO;

	@Column
	public String ACC_TYPE;

	@Column
	public Long ACC_NO;

	@Column
	public Long BANKDTL_NO;

}
