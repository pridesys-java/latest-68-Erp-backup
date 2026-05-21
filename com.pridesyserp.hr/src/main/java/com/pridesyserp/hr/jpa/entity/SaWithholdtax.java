package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import java.sql.Date; 
import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
// HR MODULE
@Entity
@Table(name ="SA_WITHHOLDTAX") 
public class SaWithholdtax   extends Model{ 

@Id
@Column(updatable = false)
public Long POL_NO;

@Column
public String POL_NAME;

@Column
public String DESCR;

@Column
public Long ELEMENT_NO;

@Column
public Date EFF_DATE;

@Column
public Double MIN_TAX_AMT;

@Column
public Long HR;

@Column
public Long PR;

@Column
public Long INV;

@Column
public Long PD;

@Column
public Long FA;

@Column
public Long OO;

@Column
public Long SL;

@Column
public String GENDER;

@Transient
public String ELEMENT_NAME;
@Transient
public List<HrTaxpolicy> TAX_POLICY_LIST;



} 
