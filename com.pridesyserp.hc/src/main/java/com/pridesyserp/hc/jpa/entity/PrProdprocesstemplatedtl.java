package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_PRODPROCESSTEMPLATEDTL")
public class PrProdprocesstemplatedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long PRODPROCESSTEMPLATEDTL_NO;

	@Column
	public Long PRODPROCESS_NO;

	@Column
	public Long PRODPROCESSTEMPLATE_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ACTIVE_FLAG;

}
