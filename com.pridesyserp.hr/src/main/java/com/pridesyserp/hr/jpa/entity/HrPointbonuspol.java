package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import java.sql.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="HR_POINTBONUSPOL") 
public class HrPointbonuspol   extends Model{ 

@Id
@Column(updatable = false)
public Long RESULTPOL_NO;

@Column
public Long JOBTITLE_NO;

@Column
public Double POINT_FROM;

@Column
public Double POINT_TO;

@Column
public Long ALLOW_ELEMENT;

@Column
public Long DEDUCTION_ELEMENT;

@Column
public Double AMT;

@Column
public Double PER;

@Column
public String PERON;

@Column
public Long AMT_DAY;

@Column
public String AMT_DAY_ON;

@Column
public Long CASH_RATIO;

@Column
public Long CHEQUE_RATIO;

@Column
public Long ACTIVE_STAT;

@Column
public Date EFFECTIVE_DATE;

@Transient
public String COMPANY_NAME;

@Transient
public String ELEMENT_NAME;

@Transient
public Long POINTPOL_NO;

@Transient
public String ALLOW_ELEMENT_NAME;

@Transient
public String DEDUCTION_ELEMENT_NAME;


} 
