package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_BULLETINTEMPLATEDTL")
public class GrBulletintemplatedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long BULLETINTEMPLATEDTL_NO;

	@Column
	public Long BULLETINTEMPLATE_NO;

	@Column
	public Long PLACE_NO;

	@Column
	public Long OPERATION_NO;

	@Column
	public Long COMPLEXITY;

	@Column
	public Long MACHINE_NO;

	@Column
	public Double SAM;

	@Column
	public String REMARKS;

	@Column
	public Long ORDER_SL;

	@Column
	public Double ALLOTTED_MANPOWER;

	@Column
	public String FOLDER_GAUGE;

	@Column
	public String NEEDLE_GAUGE;

	@Column
	public String PRESSER_FOOTS;

	@Column
	public Double PRESSER_FOOTS_NO;

	@Column
	public Double GAUGE_NO;

	@Column
	public Double NEEDLE_GAUGE_NO;

	@Column
	public Long COMPLEXITY_TYPE;

}
