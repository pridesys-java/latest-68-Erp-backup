package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_WEAVING_RECEIPE")
public class PrWeavingReceipe extends Model {

	@Id
	@Column(updatable = false)
	public Long WEAVING_RECEIPE_NO;

	@Column
	public String RECEIPE_NAME;

	@Column
	public Long GRAYSAMPLE_PROD_NO;

}
