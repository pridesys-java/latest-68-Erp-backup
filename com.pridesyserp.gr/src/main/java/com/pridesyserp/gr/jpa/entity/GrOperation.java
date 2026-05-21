package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_OPERATION")
public class GrOperation extends Model {

	@Id
	@Column(updatable = false)
	public Long OPERATION_NO;

	@Column
	public String OPERATION_ID;

	@Column
	public String OPERATION_NAME;

	@Column
	public Long BU_NO;

	@Column
	public Long PRODUCT_TYPE;

	@Column
	public String OPERATION_ALIAS;

	@Column
	public Long PLACE_NO;

	@Column
	public Double PAYMENT_DEPEND_ON;

	@Column
	public String NLS_OPERATION_NAME;

	@Column
	public Long PROCESS_NO;

	@Column
	public Double GAUGE_NO;

	@Column
	public Double PRESSER_FOOTS_NO;

	@Column
	public Double ALLOTTED_MANPOWER;

	@Column
	public String FOLDER_GAUGE;

	@Column
	public Double MACHINE_NO;

	@Column
	public String NEEDLE_GAUGE;

	@Column
	public String PRESSER_FOOTS;

	@Column
	public Double SMV;

	@Column
	public Double TARGET;

	@Column
	public Double NEEDLE_GAUGE_NO;

	@Column
	public Long COMPLEXITY_TYPE;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public String TOP_BOTTOM;

	@Column
	public String PROCESS_TYPE;

	@Column
	public Long GMT_ITEM_NO;

	@Column
	public Long BUYERSTYLE_CATEGORY_NO;

	@Column
	public Long FABRIC_TYPE_NO;

}
