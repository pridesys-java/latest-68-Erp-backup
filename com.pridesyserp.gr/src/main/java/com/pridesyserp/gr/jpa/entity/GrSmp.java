package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_SMP")
public class GrSmp extends Model {

	@Id
	@Column(updatable = false)
	public Long SMP_NO;

	@Column
	public String SMP_ID;

	@Column
	public Long SMPTYPE_NO;

	@Column
	public Long SMPPROD_TYPE_NO;

	@Column
	public Date REQUIRED_DATE;

	@Column
	public Long PRIORITY_LEVEL;

	@Column
	public String PRIORITY_NOTE;

	@Column
	public Long QTN_NO;

	@Column
	public Long OUR_REF_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public String BUYER_REF;

	@Column
	public String NOTE;

	@Column
	public Double GMT_ITEM_NO;

	@Column
	public Long SAMPLE_BU_NO;

	@Column
	public Date REQUEST_DATE;

	@Column
	public Long STATUS;

	@Column
	public String BUYERSEASON_NO;

	@Column
	public String LAST_COMMENT;

	@Column
	public Double COMMENT_STATUS;

	@Column
	public Double ATTACHMENT_COUNT;

	@Column
	public String AVAILABLE_SPECIFICATION;

	@Column
	public Long SAMPLE_STATUS;

	@Column
	public Long WASH_STATUS;

	@Column
	public Long BUYER_STATUS;

	@Column
	public Long REQ_USER_NO;

	@Column
	public String REQ_NOTE;

	@Column
	public Long INACTIVE_STAT;

	@Column
	public Long BUYERDEPT_NO;

	@Column
	public Double SAM;

	@Column
	public String MEASUREMENT_LIST;

	@Column
	public Long APPROVE_BY;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Date APPROVE_DATE;

	@Column
	public String SAMPLE_DESTINATION;

	@Column
	public Long ACC_HOLDER_NO;

	@Column
	public String PROCESS_TYPE;

	@Column
	public Double ORDERPI_NO;

	@Transient
	public List<GrSmpstyle> GR_SMPSTYLE;

}
