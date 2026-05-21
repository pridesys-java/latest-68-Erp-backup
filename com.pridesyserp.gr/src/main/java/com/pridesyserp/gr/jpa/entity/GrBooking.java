package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_BOOKING")
public class GrBooking extends Model {

	@Id
	@Column(updatable = false)
	public Long BOOKING_NO;

	@Column
	public Long INV_STATUS;

	@Column
	public Long ADVANCE_FLAG;

	@Column
	public String BOOKING_ID;

	@Column
	public String ITEM_TYPE;

	@Column
	public String BOOK_TYPE;

	@Column
	public Date BOOK_DATE;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Date DEL_DATE;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Date AGREED_DEL_DATE;

	@Column
	public Date CONFIRM_DEL_DATE;

	@Column
	public Date ACTUAL_DEL_DATE;

	@Column
	public Long PORT_NO;

	@Column
	public Date ETA_PORT;

	@Column
	public Date ETA_FACTORY;

	@Column
	public String BOOK_STATUS;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public String NOTE;

	@Column
	public Long DEL_COMPANY_NO;

	@Column
	public Long LOAD_PORT_NO;

	@Column
	public Long AUDIT_ID;

	@Column
	public Date AUDIT_DATE;

	@Column
	public Long ENTRY_TYPE;

	@Column
	public Long BOOK_INV_STATUS;

	@Column
	public Long ATTACHMENT_COUNT;

	@Column
	public Long COMMENT_STATUS;

	@Column
	public String CP;

	@Column
	public Date REQUIRED_DATE;

	@Column
	public String BOOKING_DESC;

	@Column
	public String NOMINEE_STATUS;

	@Column
	public Long EXCHANGE_RATE_USD;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long PAYMENTTERM_NO;

	@Column
	public Long DELMODE_NO;

	@Column
	public Long REF_BOOKING_NO;

	@Column
	public String COUNTRY_FACT;

	@Column
	public Long PAYMODE_NO;

	@Column
	public String ORDER_TYPE;

	@Column
	public Long ORDERPI_NO;

	@Column
	public Long SUPINQUIRY_NO;

	@Column
	public Long STATUS_NO;

	@Column
	public String STATUS_NAME;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public String STAT;

	@Column
	public Long APPROVED_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long APPSET_NO;

	@Column
	public String PROCESS_TYPE;

	@Column
	public Date YARN_DEL_DATE;

	@Column
	public Long PRE_BOOKING_FLAG;

	@Column
	public Double GMT_QTY;

	@Column
	public Double DEMAND_NO;

	@Column
	public String REF_TRN_NO;

	@Column
	public String REF_TRN_ID;

	@Transient
	public List<GrBookingitem> GR_BOOKINGITEM;

	@Transient
	public List<GrBookingmanual> GR_BOOKINGMANUAL;

	@Transient
	public List<GrBookingfab> GR_BOOKINGFAB;

	@Transient
	public List<GrBookingacc> GR_BOOKINGACC;

}
