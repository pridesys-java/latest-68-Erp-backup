package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_DESIGNFG")
public class PrDesignfg extends Model {

	@Id
	@Column(updatable = false)
	public Long DESIGNFG_NO;

	@Column
	public Long DESIGN_NO;

	@Column
	public Long OPERDTL_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long QTY_PER_FG_UOM;

	@Column
	public String DESIGNFG_DESCR;

	@Column
	public Long OVERHEAD;

	@Column
	public String OVERHEAD_TYPE;

	@Transient
	public List<PrDesignraw> PR_DESIGNRAW;

}
