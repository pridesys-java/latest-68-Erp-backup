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
@Table(name ="HR_LEAVE_SALARY_ELEMENT") 
public class HrLeaveSalaryElement   extends Model{ 

@Id
@NotNull
@Column(updatable = false)
public Long LEAVE_ELEMENT_NO;

@Column
public Long LEAVE_NO;

@Column
public Long ELEMENT_NO;

@Column
public String TYPE;

@Column
public String AMT;
@Transient
public String ELEMENT_NAME;


} 
