package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HC_SAMPLE_TRACK")
public class HcSampleTrack extends Model {

	@Id
	@Column(updatable = false)
	public Long SAMPLE_TRACK_NO;

	@Column
	public String SAMPLE_TRACK_ID;

	@Column
	public Date SAMPLE_TRACK_DATE;

	@Column
	public Long ITEM_NO;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String PRIORITY_LEVEL;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public Long ACC_HOLDER_NO;

	@Column
	public String PRIORITY_NOTE;

	@Column
	public String BUYER_COMMENT;

	@Column
	public String BUYING_MERCHAN;

	@Column
	public String SAMPLE_SIZE;

	@Column
	public Double COUNTER_STOCK;

	@Column
	public String FORECAST;

	@Column
	public Long PROD_TECHNIQUE_NO;

	@Column
	public String KRL_SAMPLE_NOTE;

	@Column
	public Long PRODUCT_TYPE_NO;

	@Column
	public String COLOR;

	@Column
	public String DESCRIPTION;

	@Column
	public Double AWB_NUMBER;

	@Column
	public String SAMPLE_TYPE;

	@Column
	public Date DEVELOP_REQ_DATE;

	@Column
	public Long REQ_TO_EMP;

	@Column
	public Double SAMPLE_SENT;

	@Column
	public Double SAMPLE_QTY;

	@Column
	public String DEST_SAMPLE_RECEIVER;

	@Column
	public Date SAMPLE_REQ_DATE;

	@Column
	public Date SAMPLE_DELIVER_ON;

	@Column
	public Double STATUS_NO;

	@Column
	public Double NEXT_STATUS_NO;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public String APPROVE_STATUS;

	@Column
	public Long APPSET_NO;

	@Transient
	List<HcSampleTrackdtl> HC_SAMPLE_TRACKDTL;

}
