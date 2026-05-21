package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "IN_ITEM_CONSUMPTION")
public class InItemConsumption extends Model {

	@Id
	@Column(updatable = false)
	public Long CONS_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long USED_PLACE;

	@Column
	public Long RM_ITEM_NO;

	@Column
	public String REF_CODE;

	@Column
	public Double USED_PC;

	@Column
	public Double CONSUMPTION_QTY;

	@Column
	public String TYPE;

	@Column
	public String DESCR;

	@Column
	public Double ACTUAL;

	@Column
	public String YARN_TYPE;

	@Column
	public String ITEM_TYPE;

	@Column
	public Long SUB_PROCESS_NO;

	@Column
	public String COLOR;

	@Column
	public Double DYEING_FLAG;

	@Column
	public String SHORT_NAME;

	@Column
	public Long GSM_MAX;

	@Column
	public Long GSM_MIN;

	@Column
	public String COLOR_CODE;

	@Column
	public Long ITEMCOLORGROUP_NO;

	@Column
	public Long PROCESS_NO;

	@Column
	public Double USED_PCT;

	@Column
	public String COMPOSITION_NAME;

	@Column
	public Double CRIMP;

	@Column
	public Double TWIST;

	@Column
	public Double PLY;

	@Column
	public Long COLOR_FLAG;

	@Column
	public Double COLOR_PCT;

}
