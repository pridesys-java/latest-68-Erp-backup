package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import java.sql.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="HR_LATEPOL") 
public class HrLatepol   extends Model{ 

@Id
@Column(updatable = false)
public Long LATEPOL_NO;

@Column
public Long ELEMENT_NO;

@Column
public Long JOB_LOC_NO;

@Column
public Long HR_TYPE_NO;

@Column
public Long JOB_TYPE_NO;

@Column
public Long EMP_TYPE_NO;

@Column
public Long BU_NO;

@Column
public Long JOBTITLE_NO;

@Column
public Long EMP_NO;

@Column
public String LATE_DAY_TYPE;

@Column
public Double LATE_DAY;

@Column
public Double LATE_FROM;

@Column
public Double LATE_TO;

@Column
public Double AMT;

@Column
public Double PER;

@Column
public String PERON;

@Column
public Double MAX_ALLOW_MIN;

@Column
public Double MAX_AMT;

@Column
public Long WORKING_DAY_ONLY;

@Column
public Long IS_DAY_SEQ;

@Column
public Long EFFECT_ON_ATTNBONUS;

@Column
public Double CASH_RATIO;

@Column
public Double CHEQUE_RATIO;

@Column
public Double PROVISION_MONTH;

@Column
public Date RULE_DATE;

@Column
public Double MAX_LATE_APPROVE;

@Transient
public String ELEMENT_NAME;

@Transient
public String JOBLOC_NAME;


@Transient
public String DTL_NAME;

@Transient
public String BU_NAME_ORG;

@Transient
public String JOBTITLE;

@Transient
public String EMP_NAME_ID;


} 
