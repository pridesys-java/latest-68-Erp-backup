/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_BOOKINGFAB")
public class GrBookingFab extends Model {

	@Id
	@Column(updatable = false)
	public Long BOOKINGFAB_NO;

	@Column
	public Long BOOKINGITEM_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public String BOOK_ID_01;

	@Column
	public Long ITEM_NO;

	@Column
	public String FAB_DESC;

	@Column
	public Long WIDTH;

	@Column
	public String ITEM_COLOR;

	@Column
	public Long BOOKING_NO;

	@Column
	public Long LOT;

	@Column
	public Long UOM_NO;

	@Column
	public Long REF_BOOKINGFAB_NO;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Long GSM;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public Long WEIGHT_REQ_QTY;

	@Column
	public Long SIZE_LENGTH;

	@Column
	public Long SIZE_WIDTH;

	@Column
	public Double WEIGHT_PER_UNIT;

	@Column
	public Double WASTAGE_PCT;

	@Column
	public Double REQUIRED_QTY;

	@Column
	public Double BOOK_QTY;

	@Column
	public Double UNIT_RATE;

	@Column
	public Double UNIT_CONVERSION;

	@Column
	public Double GMT_QTY;

}
