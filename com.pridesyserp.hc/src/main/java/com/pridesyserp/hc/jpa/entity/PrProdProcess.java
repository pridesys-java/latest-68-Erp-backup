package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_PRODPROCESS")
public class PrProdProcess extends Model {

	@Id
	@Column(updatable = false)
	public Long PRODPROCESS_NO;

	@Column
	public String PRODPROCESS_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public Long BU_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long UOM_NO;

	@Column
	public Long ACTIVE_FLAG;

}
