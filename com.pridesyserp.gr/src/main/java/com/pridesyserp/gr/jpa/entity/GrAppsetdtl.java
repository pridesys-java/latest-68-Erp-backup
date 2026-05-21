package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_APPSETDTL")
public class GrAppsetdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long APPSETDTL_NO;

	@Column
	public Long APPSET_NO;

	@Column
	public String TASK_NAME;

	@Column
	public Double STATUS_NO;

	@Column
	public Double NEXT_STATUS_NO;

	@Column
	public Long SCHEDULE_FLAG;

	@Column
	public Double REVISE_STATUS_NO;

	@Column
	public Long CAN_EDIT_UPTO_STATUS;

	@Column
	public Long CAN_OPEN_LC_AFTER_STATUS;

	@Column
	public Long SIGNATURE_TYPE_NO;

	@Column
	public Long IF_DIGITAL_SIGNATURE;

	@Column
	public Long IF_INITIATOR_DEPT_APP;

	@Column
	public String TASK_TYPE;

	@Column
	public String SIGNATURE_HEAD;

	@Column
	public Long AUDITED_VALUE_FALG;

	@Column
	public Long ACCEPTANCE_VALUE_FALG;

	@Column
	public Long INV_VALUE_FALG;

	@Column
	public Long MRR_VALUE_FALG;

	@Column
	public Long AUTO_ACCEPTANCE_VALUE_FALG;

	@Column
	public Long CS_ACTIVE_FLAG;

	@Column
	public Long ESTIMATION_APPROVE_FLAG;

	@Column
	public Long ESTIMATION_RATE_UPDATE_FLAG;

	@Column
	public Long ESTIMATION_CONSUM_UPDATE_FLAG;

	@Column
	public Long DRAFT_FLAG;

	@Column
	public Double APV_DURATION;
	
	@Transient
	List<GrAppuser> GR_APPUSER;

}
