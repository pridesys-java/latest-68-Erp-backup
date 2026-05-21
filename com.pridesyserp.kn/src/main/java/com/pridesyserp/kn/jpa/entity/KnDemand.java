package com.pridesyserp.kn.jpa.entity;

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
@Table(name = "KN_DEMAND")
public class KnDemand extends Model {

	@Id
	@Column(updatable = false)
	public Long DEMAND_NO;

	@Column
	public String DEMAND_ID;

	@Column
	public String DEMAND_TYPE;

	@Column
	public Date DEMAND_DATE;

	@Column
	public Long DEMAND_FROM;

	@Column
	public Long DEMAND_TO;

	@Column
	public Long DEMAND_BY;

	@Column
	public Date EXPECTED_DATE;

	@Column
	public String DESCR;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Long SETTLED_FLAG;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long CHECK_FLAG;

	@Column
	public Long CHECK_BY;

	@Column
	public Date CHECK_DATE;

	@Column
	public Long SUBMIT_FLAG;

	@Column
	public Long SUBMIT_BY;

	@Column
	public Long BUYER_NO;

	@Column
	public Date SUBMIT_DATE;

	@Column
	public Long ORDERPI_NO;
	
	@Column
	public Double STATUS_NO;
	
	@Column
	public Double NEXT_STATUS_NO;
	
	@Column
	public Double SEND_BACK_STATUS_NO;

	@Transient
	public List<GrDemandyarnitem> GR_DEMANDYARNITEM;

	@Transient
	public List<KnDemanditem> KN_DEMANDITEM;

	@Transient
	public List<KnDemandQainfo> KN_DEMAND_QAINFO;


}
