package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LEAVEOPBAL")
public class HrLeaveopbal extends Model {

	@Id
	@Column(updatable = false)
	public Long TRAN_NO;

	@Column
	public Long LEAVE_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Date OP_DATE;

	@Column
	public Double OBAL_HOUR;

	@Column
	public Long PERIOD_NO;

	@Column
	public Long ENJOYED;

	@Column
	public Double CLOSING_FOR_NEXT;

	@Column
	public Double FORWARDED_DUE_BAL;

	@Column
	public Double TEMP_OBAL_HOUR;

	@Column
	public Double EARN_HOUR;

	@Column
	public Long CLOSE_PERIOD;

	@Column
	public Long PROCESS_BY_SYSTEM_FLAG;

	@Column
	public Double PAYMENT_DAYS;

	@Column
	public Double OLD_EL_BALANCE;

	@Column
	public Date PROCESS_FROM_DATE;

	@Column
	public Date PROCESS_TO_DATE;

	@Column
	public Long MST_TRAN_NO;

	@Column
	public Long PAYMENT_PROCESSED;

	@Transient
	public String JOBTITLE;

	@Transient
	public Long JOBTITLE_NO;

	@Transient
	public String BU_NAME;

	@Transient
	public Long BU_NO;

	@Transient
	public String EMP_NAME_ID;

	@Transient
	public Date JOIN_DATE;

	@Transient
	public Long OBAL_DAY;

	@Transient
	public Long ENJOYED_DAY;

	@Transient
	public Long ENCASHED_DAY;
	@Transient
	public Long CBAL_DAY;

	@Transient
	public String OP_DATE_STR;

	@Transient
	public String HR_TYPE;

	@Transient
	public String EMP_TYPE_NAME;

	@Transient
	public Long HR_LEAVE_HOUR;
	@Transient
	public String OPENING;

	@Transient
	public String IS_DTLSELECT;

	@Transient
	public Long OPENING_DAYBAL;

	@Transient
	public String EMP_ID;

	@Transient
	public Long OPN_BAL;

}
