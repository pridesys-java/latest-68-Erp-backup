package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_COMPANY_CONFIG")
public class InCompanyConfig extends Model {

	@Id
	@Column(updatable = false)
	public Long COMPANY_CONFIG_NO;

	@Column
	public Long CONFIG_COMPANY_NO;

	@Column
	public String FIFO_BASED_ON;

	@Column
	public Long FIFO_DATE_VALIDATEION;

	@Column
	public Long CHEMICAL_BU_NO;

	@Column
	public Long PER_REQ_BU_NO;

	@Column
	public Long AUTO_DO_GEN;

}
