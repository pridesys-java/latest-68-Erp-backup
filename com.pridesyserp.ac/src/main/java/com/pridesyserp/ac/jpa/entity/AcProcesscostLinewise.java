package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_PROCESSCOST_LINEWISE")
public class AcProcesscostLinewise extends Model {

	@Id
	@Column
	public Long PROCESSCOST_LINEWISE_NO;

	@Column
	public Long PROCESSCOST_NO;

	@Column
	public Long LINE_NO;

	@Column
	public Long OVERHEAD_COST;

}
