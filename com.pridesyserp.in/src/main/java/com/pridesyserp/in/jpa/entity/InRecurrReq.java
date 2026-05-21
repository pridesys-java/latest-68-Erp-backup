package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 * @author Md. Meher Dewan on 18 Mar 2025
 */

@Entity
@Table(name = "IN_RECURR_REQ")
public class InRecurrReq extends Model {

	@Id
	@Column(updatable = false)
	public Long REQ_NO;

	@Column
	public String REQ_ID;

	@Column
	public Date REQ_DATE;

	@Column
	public Long REQ_FROM;

	@Column
	public Long REQ_TO;

	@Column
	public Long REQ_BY;

	@Column
	public Long SUBMIT_FLAG;

	@Column
	public Long SUBMIT_BY;

	@Column
	public Date SUBMIT_DATE;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long PAYMENT_FLAG;

	@Column
	public Long PAYMENT_BY;

	@Column
	public Date PAYMENT_DATE;

	@Column
	public String DESCR;

	@Column
	public String REQ_STATUS;

	@Column
	public Long REF_REQ_NO;

	@Column
	public Long POST_FLAG;

	@Column
	public Date POST_DATE;

	@Column
	public Long V_NO;

	@Column
	public Long POST_BY;

	@Column
	public String JUSTIFICATION;

	@Column
	public String FILE_NO;

	@Column
	public Date FILE_DATE;

	@Column
	public String REQ_FOR;

	@Transient
	public List<InRecurrReqdtl> IN_RECURR_REQDTL;

}
