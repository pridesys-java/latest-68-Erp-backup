package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_PRODWASTAGECAUSE")
public class InPrProdwastagecause extends Model {

	@Id
	@Column(updatable = false)
	public Long PRODWASTAGECAUSE_NO;

	@Column
	public String PRODWASTAGECAUSE;

	@Column
	public String REASON;

}
