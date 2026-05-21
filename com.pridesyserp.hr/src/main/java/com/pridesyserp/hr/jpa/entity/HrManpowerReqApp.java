package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="HR_MANPOWER_REQ_APP") 
public class HrManpowerReqApp   extends Model{ 

@Id
@Column(updatable = false)
public Long APPROVAL_NO;

@Column
public Long EMP_NO;

@Column
public String APRV_FLAG;

@Column
public String DESCR;

@Column
public Long MANPOWERREQ_NO;

@Column
public Date APPROVE_DATE;

@Column
public Long APP_NO;

@Column
public Long LEVEL_SEQ;

@Column
public String DIRECT_FLAG;


} 
