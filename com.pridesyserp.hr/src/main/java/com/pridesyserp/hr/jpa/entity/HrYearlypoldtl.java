package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="HR_YEARLYPOLDTL") 
public class HrYearlypoldtl   extends Model{ 

@Id
@Column(updatable = false)
public Long YEARLYPOLDTL_NO;

@Column
public Long YEARLYPOL_NO;

@Column
public String PERON;

@Column
public Double PER;

@Column
public Double AMT;

@Column
public Long YEAR;

@Column
public Double MAX_AMT;

@Column
public Long CASH_RATIO;

@Column
public Long CHEQUE_RATIO;

} 
