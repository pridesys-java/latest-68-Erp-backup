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
@Table(name ="HR_SERVICES_DTL") 
public class HrServicesDtl   extends Model{ 

@Id
@NotNull
@Column(updatable = false)
public Long SERVICEDTL_NO;

@Column
public Long SERVICES_NO;

@Column
public Long ITEM_NO;

@Column
public Long REQUIRED_QTY;

@Column
public Long UOM_NO;

@Column
public String REMARKS;

 @Transient
  public String ITEM_NAME;

 @Transient
  public String UOM_NAME;

 
 

} 
