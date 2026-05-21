package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LEAVEOPBAL_MST")
public class HrLeaveopbalMst extends Model {

	@Id
	@Column(updatable = false)
	public Long MST_TRAN_NO;

	@Column
	public String MST_TRAN_ID;

	@Column
	public Date MST_TRAN_DATE;

	@Column
	public Date MST_PROCESS_TO_DATE;

	@Column
	public Long FS_PROCESS;

	@Column
	public Date PAYMENT_DATE;

	@Transient
	public List<HrLeaveopbal> DTL_LIST;

}
