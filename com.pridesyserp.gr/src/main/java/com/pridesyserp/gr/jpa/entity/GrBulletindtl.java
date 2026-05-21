package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_BULLETINDTL")
public class GrBulletindtl extends Model {

	@Id
	@Column(updatable = false)
	public Long BULLETINDTL_NO;

	@Column
	public Long BULLETIN_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public Long MACHINE_NO;

	@Column
	public Double SAM_O;

	@Column
	public Double ALLOTED_O;

	@Column
	public String FOLDER_GAUGE;

	@Column
	public String PRESSER_FOOTS;

	@Column
	public String REMARKS;

	@Column
	public String STATUS;

	@Column
	public Long OPERATION_NO;

	@Column
	public Double BPC;

	@Column
	public Double NBPC;

	@Column
	public Double SAM_H;

	@Column
	public Double SAM_I;

	@Column
	public Double ALLOTED_H;

	@Column
	public Double ALLOTED_I;

	@Column
	public String BALANCING;

	@Column
	public String NEEDLE_GAUGE;

	@Column
	public Long PLACE_NO;

	@Column
	public Long IF_QC_TABLE;

	@Column
	public Double NO_OF_MACHINE;

	@Column
	public Long COMPLEXITY_TYPE;

}
