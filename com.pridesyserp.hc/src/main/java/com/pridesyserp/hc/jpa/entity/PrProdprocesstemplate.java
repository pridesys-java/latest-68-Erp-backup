package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_PRODPROCESSTEMPLATE")
public class PrProdprocesstemplate extends Model {

	@Id
	@Column(updatable = false)
	public Long PRODPROCESSTEMPLATE_NO;

	@Column
	public String PRODPROCESSTEMPLATE_NAME;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ACTIVE_FLAG;

	@Transient
	public List<PrProdprocesstemplatedtl> PR_PRODPROCESSTEMPLATEDTL;

}
