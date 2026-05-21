package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_DEL_SCHEDULE")
public class SlDelSchedule extends Model {

	@Id
	@Column(updatable = false)
	public Long DEL_SCHEDULE_NO;

	@Column
	public Long TRN_NO;

	@Column
	public String DRIVER_NAME;

	@Column
	public Long DELIVERY_QTY;

	@Column
	public Date SCHEDULE_TIME;

	@Column
	public Date RECEIVE_TIME;

	@Column
	public Long RECEIVE_FLAG;

	@Column
	public String SS_CHECKED_ON;

	@Column
	public Long STORE_EMP_NO;

	@Column
	public Long DRIVER_EMP_NO;

	@Column
	public Long DRIVER_RCV_FLG;

	@Column
	public Long STORE_EMP_RCV_FLG;

	@Column
	public Long RATING_NO;

}
