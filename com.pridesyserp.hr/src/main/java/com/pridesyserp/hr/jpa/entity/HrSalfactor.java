package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="HR_SALFACTOR") 
public class HrSalfactor   extends Model{ 

@Id
@Column(updatable = false)
public Long SALFACTOR_NO;

@Column
public String FACTOR_NAME;

@Column
public String TYPE;

@Column
public String DESCR;

@Column
public Long ACTIVE;

} 
