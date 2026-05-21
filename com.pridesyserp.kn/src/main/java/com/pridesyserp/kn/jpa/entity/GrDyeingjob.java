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
@Table(name ="GR_DYEINGJOB") 
public class GrDyeingjob extends Model{ 

	@Id
	@Column(updatable = false)
	public Long DYEINGJOB_NO;

	@Column
	public String DYEINGJOB_ID;

	@Column
	public Long DYEINGJOB_TYPE;

	@Column
	public Date DYEINGJOB_DATE;

	@Column
	public Date EXPECTED_DATE;

	@Column
	public Long JOB_STATUS;

	@Column
	public Long KNITPLAN_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public Long ORDERPI_NO;

	@Column
	public String DYEING_COLOR;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long CUSTOMER_TYPE;

	@Column
	public String CP;

	@Column
	public String WORK_ORDER_NO;

	@Column
	public Date WORK_ORDER_DATE;

	@Column
	public String PI_NUMBER;

	@Column
	public Date PI_DATE;

	@Column
	public Long PI_VALUE;

	@Column
	public String LC_NO;

	@Column
	public Date LC_DATE;

	@Column
	public Long LC_VALUE;

	@Column
	public String LABDIP_NO;

	@Column
	public String PARTICULAR;

	@Column
	public Long INACTIVE_STAT;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public Long USEDPLACE_NO;

	    @Transient
    public List<GrDyeingjobdtl> GR_DYEINGJOBDTL;

    @Transient
    public List<GrDyeingjobprocess> GR_DYEINGJOBPROCESS;

    //#IMPORT_SECTION#

} 
