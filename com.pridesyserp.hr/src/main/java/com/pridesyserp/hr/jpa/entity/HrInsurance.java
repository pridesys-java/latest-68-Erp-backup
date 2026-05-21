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
@Table(name ="HR_INSURANCE") 
public class HrInsurance   extends Model{ 

@Id
@NotNull
@Column(updatable = false)
public Long INSURANCE_NO;

@Column
public String COMPANY_NAME;

@Column
public String COMPANY_ADDRESS;

@Column
public String COMPANY_PHONE;

@Column
public Double INSURANCE_AMOUNT;

@Column
public Date START_DATE;

@Column
public Date END_DATE;

@Column
public Long EMP_NO;

@Column
public Long INSURANCE_TYPE_NO;

@Column
public String INSURANCE_DOC_NO;


} 
