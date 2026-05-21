package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_DOC_ATTACH")
public class SlDocAttach extends Model {

	@Id
	@Column(updatable = false)
	public Long DOCATTDTL_NO;

	@Column
	public Long DOC_NO;

	@Column
	public String DOC_REF_ID;

	@Column
	public String DOC_NAME;

	@Column
	public Long DOC_QTY;

	@Column
	public Long REPORT_SL_NO;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Long ORGINAL_QTY;

	@Column
	public Long SL_NO;

}
