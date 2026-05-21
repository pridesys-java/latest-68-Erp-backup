package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_PROD_TECHNIQUE")
public class HcProdTechnique extends Model {

	@Id
	@Column(updatable = false)
	public Long PROD_TECHNIQUE_NO;

	@Column
	public String PROD_TECHNIQUE_NAME;

	@Column
	public Long ACTIVE_FLAG;

}
