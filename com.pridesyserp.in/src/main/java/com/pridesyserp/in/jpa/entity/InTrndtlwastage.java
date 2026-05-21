package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_TRNDTLWASTAGE")
public class InTrndtlwastage extends Model {

	@Id
	@Column(updatable = false)
	public Long TRNDTLWASTAGE_NO;

	@Column
	public Long TRND_NO;

	@Column
	public Long PRODWASTAGECAUSE_NO;

	@Column
	public Double WASTAGE_QTY;

	@Column
	public String REASON;

}
