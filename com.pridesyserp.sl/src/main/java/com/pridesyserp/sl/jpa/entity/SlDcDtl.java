package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_DC_DTL")
public class SlDcDtl extends Model {

	@Id
	@Column(updatable = false)
	public Long PI_NO;

	@Column
	public String PI_ID;

	@Column
	public Date PI_DATE;

	@Column
	public String SO_ID;

	@Column
	public Date ORDER_DATE;

	@Column
	public Long TRN_NO;

	@Column
	public String TRN_ID;

	@Column
	public Date TRN_DATE;

	@Column
	public Long ISU_QTY;

	@Column
	public Long RTN_QTY;

}
