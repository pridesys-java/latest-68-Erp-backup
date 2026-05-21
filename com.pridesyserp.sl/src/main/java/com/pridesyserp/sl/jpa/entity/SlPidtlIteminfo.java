package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_PIDTL_ITEMINFO")
public class SlPidtlIteminfo extends Model {

	@Id
	@Column(updatable = false)
	public Long PIDTL_ITEM_NO;

	@Column
	public Long PI_NO;

	@Column
	public Long PIDTL_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String ITEM_ID;

	@Column
	public String ITEM_NAME;

	@Column
	public Long SUBITEM_OF;

	@Column
	public String SUBITEM_OF_NAME;

	@Column
	public String COMPOSITION;

	@Column
	public String CONSTRUCTION;

	@Column
	public String YARN_COUNT;

	@Column
	public String WEAVING;

	@Column
	public String WIDTH;

	@Column
	public Long VERSION_NO;

	@Column
	public String SHRINKAGE_DESC;

	@Column
	public Double WEIGHT_BA;

	@Column
	public Double WEIGHT;

	@Column
	public String COLOR;

	@Column
	public String WARP_CONSUMPTION;

	@Column
	public String WEFT_CONSUMPTION;

	@Column
	public Long T_ENDS;

	@Column
	public String SHRINKAGE_WIDTH;

	@Column
	public String D1;

	@Column
	public String E1;

	@Column
	public Long WEIGHT_MU_ID;

	@Column
	public String SHRINKAGE_AHW;

	@Column
	public String SHRINKAGE_WEFT_AHW;

}
