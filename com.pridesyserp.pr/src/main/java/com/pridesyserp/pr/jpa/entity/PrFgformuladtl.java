package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_FGFORMULADTL")
public class PrFgformuladtl extends Model {

	@Id
	@Column(updatable = false)
	public Long FGFORMULADTL_NO;

	@Column
	public Long SL_NO;

	@Column
	public String VAL_NAME;

	@Column
	public Long VAL;

	@Column
	public Long EDIT_FLG;

	@Column
	public Long SHOW_IN_REPORT;

	@Column
	public Long MACHINEFG_NO;

}
