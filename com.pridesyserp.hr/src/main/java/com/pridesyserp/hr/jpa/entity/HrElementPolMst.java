package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_ELEMENT_POL_MST")
public class HrElementPolMst extends Model {

	@Id
	@Column(updatable = false)
	public Long ELEMENT_POL_MST_NO;

	@Column
	public Long HOUR_SLAB_FLAG;

	@Column
	public String ELEMENT_POL_MST_ID;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long PROCESS_WITH_SALARY;

	@Column
	public Long LOOKUPDTL_NO;

	@Transient
	public String ELEMENT_NAME;

	@Transient
	public List<HrElementPolDtl> DTL_LIST;

	@Transient
	public List<HrBillPol> BILL_DTL_LIST;

}
