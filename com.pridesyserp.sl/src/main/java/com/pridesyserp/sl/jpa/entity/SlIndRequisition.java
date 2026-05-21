package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_IND_REQUISITION")
public class SlIndRequisition extends Model {

	@Id
	@Column(updatable = false)
	public Long INDREQ_NO;

	@Column
	public String INDREQ_ID;

	@Column
	public Date INDREQ_DATE;

	@Column
	public String DESCR;

	@Column
	public Long INDREQ_BY;

	@Column
	public Long AREA_NO;

	@Column
	public Date EXPECTED_DATE;

	@Column
	public Long URGENT_FLAG;

	@Column
	public Long INDREQ_STATUS;

	@Column
	public Long CUR_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long SOURCE_CUSTOMER_NO;

	@Column
	public Long OG_NO;

	@Column
	public Long APPROVE_BY;

	@Column
	public String REMARKS;

	@Column
	public String CONTRACT_PERSON_NAME;

	@Column
	public String CONTRACT_PERSON_PHONE;

	@Column
	public String CONTRACT_PERSON_EMAIL;

	@Column
	public Long INDENT_TYPE_NO;

	@Column
	public Long INDREQ_USER_NO;

	@Column
	public Long CONTRACT_PERSON_NO;

	@Column
	public Long BU_NO;

	@Transient
	public List<SlIndRequisitiondtl> SL_IND_REQUISITIONDTL;

}
