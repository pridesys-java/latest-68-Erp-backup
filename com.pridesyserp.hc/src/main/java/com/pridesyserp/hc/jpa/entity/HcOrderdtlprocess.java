package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_ORDERDTLPROCESS")
public class HcOrderdtlprocess extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERDTLPROCESS_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public Long PROCESS_NO;

	@Column
	public Long ORDERDTL_NO;

}
