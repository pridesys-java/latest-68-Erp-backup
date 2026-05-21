package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_BOOKINGACC")
public class GrBookingacc extends Model {

	@Id
	@Column(updatable = false)
	public Long BOOKINGACC_NO;

	@Column
	public Long BOOKINGITEM_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public String BOOK_ID_01;

	@Column
	public Long ITEM_NO;

	@Column
	public String ITEM_DESC;

	@Column
	public String ITEM_SIZE;

	@Column
	public String ITEM_COLOR;

	@Column
	public Double REQUIRED_QTY;

	@Column
	public Double BOOK_QTY;

	@Column
	public Double UNIT_RATE;

	@Column
	public String ITEM_CODE_SPEC;

	@Column
	public Double GMT_QTY;

	@Column
	public Long BOOKING_NO;

	@Column
	public Long LOT;

	@Column
	public Long UNIT_CONVERSION;

	@Column
	public Long UOM_NO;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Long REF_BOOKINGACC_NO;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public Double UNIT_CONSUM;

	@Column
	public String ITEM_SIZE_DISPLAY;

	@Column
	public String ITEM_COLOR_DISPLAY;

	@Column
	public String GMT_SIZE;

	@Column
	public String GMT_COLOR;

}
