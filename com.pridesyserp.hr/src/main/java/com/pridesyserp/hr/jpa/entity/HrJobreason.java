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
@Table(name ="HR_JOBREASON") 
public class HrJobreason   extends Model{ 

@Id
@Column(updatable = false)
public Long REASON_NO;

@Column
public String REASON;

@Column
public String DESCR;


} 
