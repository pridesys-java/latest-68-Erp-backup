package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_OPER")
public class PrOper extends Model {

	@Id
	@Column(updatable = false)
	public Long OPER_NO;

	@Column
	public String OPER_NAME;

	@Column
	public String PRD_PLAN_ALIAS;

	@Transient
	public List<PrOperdtl> PR_OPERDTL;
	
}
