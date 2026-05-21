package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ORDERFABSIZEDIA")
public class GrOrderfabsizedia extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERFABSIZEDIA_NO;

	@Column
	public String ORDERFABSIZEDIA_ID;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public String GMT_SIZE;

	@Column
	public Double DIA;

	@Column
	public Double STITCH_LENGTH;

	@Column
	public Double GAUGE;

	@Column
	public Long FORMATION_TYPE;

	@Column
	public Long ORDER_SL;

	@Column
	public Long ORDERSIZE_NO;

	@Column
	public Double SIZE_LENGTH;

	@Column
	public Double SIZE_WIDTH;

	@Column
	public Double WEIGHT_PER_UNIT;

	// #IMPORT_SECTION#

}
