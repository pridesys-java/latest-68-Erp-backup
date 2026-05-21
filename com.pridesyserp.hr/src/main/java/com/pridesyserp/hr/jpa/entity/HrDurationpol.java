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
@Table(name ="HR_DURATIONPOL") 
public class HrDurationpol   extends Model{ 

@Column
public Long DURATION_COUNT;

@Column
public String DESCR;

@Id
@Column(updatable = false)
public Long DURATION_POL_NO;

@Column
public String POL_TYPE;

@Column
public Long JOBLOC_NO;

@Column
public Long JOBGROUP_NO;

@Column
public Long MASTER_POL_NO;

@Column
public Long OFF_DAY;

@Column
public Long SHIFT_NO;

 @Transient
    public String SHIFT_ID;


} 
