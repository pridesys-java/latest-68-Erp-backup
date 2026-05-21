package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ITEMRETURNDTL")
public class GrItemreturndtl extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEMRETURNDTL_NO;

	@Column
	public Long ITEMRETURN_NO;

	@Column
	public Long OUR_REF_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String ITEM_DESCRIPTION;

	@Column
	public String ITEM_COLOR;

	@Column
	public String ITEM_SIZE;

	@Column
	public String ITEM_CODE_SPEC;

	@Column
	public Double WIDTH;

	@Column
	public Long UOM_NO;

	@Column
	public Double RECEIVE_QTY;

	@Column
	public Double USED_QTY;

	@Column
	public Double RETURN_QTY;

	@Column
	public Double CUTPC_QTY;

	@Column
	public Long OG_NO;

	@Column
	public Long REJECT_CAUSE_NO;

	@Column
	public Long GMT_GRADE_NO;

	@Column
	public String REMARKS;

	@Column
	public Double ROLE_QTY;

	@Column
	public Double USEDPLACE_NO;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Long REQDTL_NO;

	@Transient
	public List<GrItemreturnsrl> GR_ITEMRETURNSRL;

}
