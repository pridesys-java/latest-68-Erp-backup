package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
//import com.pridesyserp.core.anotation.*;
import java.util.Date;
//import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
//import javax.persistence.Transient;

@Entity
@Table(name = "GR_PROJECTIONDTL")
public class KnProjectiondtl extends Model {

	@Id
	@Column(updatable = false)
	public Long PROJECTIONDTL_NO;

	@Column
	public Long PROJECTION_NO;

	@Column
	public Long PROJECTION_LOT;

	@Column
	public Long PROJECTION_QTY;

	@Column
	public Date DEL_DATE;

	@Column
	public Long DEL_WEEK;

	@Column
	public Date EXP_CON_DATE;

	@Column
	public String DESCRIPTION;

	@Column
	public String PROJECTION_PO_NO;

	@Column
	public Date POSSIBAL_PCD;

	@Column
	public Long OPD_WEEK;

	@Column
	public Long PCD_WEEK;

	// #IMPORT_SECTION#
}
