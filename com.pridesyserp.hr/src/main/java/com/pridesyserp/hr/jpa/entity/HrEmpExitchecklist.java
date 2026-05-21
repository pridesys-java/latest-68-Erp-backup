package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_EMP_EXITCHECKLIST")
public class HrEmpExitchecklist extends Model {

	@Id
	@Column(updatable = false)
	public Long EMP_EXITCHECKLIST_NO;

	@Column
	public Long BUCHECKLIST_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public Long SUBMIT_FLAG;

	@Column
	public Long SUBMIT_BY;

	@Column
	public Date SUBMIT_DATE;

	@Column
	public String REMARKS;

	@Column
	public Long FSTRAN_NO;

}
