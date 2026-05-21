package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_PROCESSTEMPLATEDTL")
public class PrProcesstemplatedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long PROCESSTEMPLATEDTL_NO;

	@Column
	public Long PROCESSTEMPLATE_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Long ORDER_SL;
}
