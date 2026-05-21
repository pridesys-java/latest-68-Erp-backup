package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_BOOKINGORDER")
public class GrBookingorder extends Model {

	@Id
	@Column(updatable = false)
	public Long BOOKINGORDER_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public Long BOOKINGITEM_NO;

	@Column
	public Long STATUS;

	@Column
	public String NOTE;

	@Column
	public Long BOOKINGORDER_QTY;

	@Column
	public String ITEM_CODE_SPEC;

	@Column
	public Long ORDERCOUNTRYDTL_NO;

	@Transient
	public List<GrBookingaccdtl> GR_BOOKINGACCDTL;

}
