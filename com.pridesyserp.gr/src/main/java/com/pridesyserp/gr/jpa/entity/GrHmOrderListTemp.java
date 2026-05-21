package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import lombok.Data;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Data
@Entity
@Table(name = "GR_HM_ORDER_LIST_TEMP")
public class GrHmOrderListTemp extends Model {

	@Id
	@Column(name = "ORDER_LIST_NO", updatable = false)
	private Long orderListNo;

	@Column(name = "ORDER_DATE")
	private Date date;

	@Column(name = "SUPPLIER_ID")
	private Long supplierId;

	@Column(name = "ORDER_NUMBER", nullable = false)
	private Long orderNumber;

	@Column(name = "SEASON")
	private Long season;

	@Column(name = "STATUS")
	private String status;

}
