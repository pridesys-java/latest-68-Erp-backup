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
@Table(name ="HR_SALARYLINE_DISPLAY") 
public class HrSalarylineDisplay   extends Model{ 

@Id
@NotNull
@Column(updatable = false)
public Long SALARYLINE_DISPLAY_NO;

@TableId
@Column(updatable = false)
public String SALARYLINE_DISPLAY_ID;

@Column
public Long EFFECT_ON_COMPANY;

@Column
public Long BU_NO;

@Transient
public String BU_NAME;


} 
