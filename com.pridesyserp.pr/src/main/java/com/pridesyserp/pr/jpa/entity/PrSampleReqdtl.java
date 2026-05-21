package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_SAMPLE_REQDTL")
public class PrSampleReqdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long SAMPLE_REQDTL_NO;

	@Column
	public Long SAMPLE_REQ_NO;

	@Column
	public String FINISH_COLOR;

	@Column
	public String LAB_DIP;

	@Column
	public Long GREIGE_QTY;

	@Column
	public Long EXTRA_PCT;

	@Column
	public Long TOTAL_QTY;

	@Column
	public Long UOM_NO;

	@Column
	public String MAJOR_CATEGORY;

}
