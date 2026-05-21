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
@Table(name ="HR_HOURLYPAYMENTPOL") 
public class HrHourlypaymentpol   extends Model{ 

@Id
@NotNull
@Column(updatable = false)
public Long HOURLYPAYMENTPOL_NO;

@TableId
@Column(updatable = false)
public String HOURLYPAYMENTPOL_ID;

@Column
public Long JOB_TYPE_NO;

@Column
public Long JOBTITLE_NO;

@Column
public Long BU_NO;

@Column
public Long EMP_NO;

@Column
public Long ELEMENT_NO;

@Column
public Long AVG_WH_PERDAY;

@Column
public Long WORKING_DAY_FLAG;

@Column
public Long WEEKEND1_FLAG;

@Column
public Long WEEKEND2_FLAG;

@Column
public Long HOLIDAY_FLAG;

@Column
public Long DEPENDENCY_SL;

@Column
public Long MINIMUM_WH;

@Column
public Long MAXIMUM_WH;

@Column
public Double FIXED_RATE;

@Column
public Long PCT;

@Column
public String PCT_ON;

@Column
public String FORMULA_ON;

@Column
public Double FORMULA_DIVISION;

@Column
public Double FORMULA_MULTIPLY;

@Column
public Long ROUND_MIN;

@Column
public Long HOUR_COUNT_START;


} 
