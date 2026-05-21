package com.pridesyserp.sl.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="SL_SALESREP") 
public class SlSalesrep   extends Model{ 

@Id
@Column(updatable = false)
public Long SALESREP_NO;

@Column
public Long EMP_NO;

@Column
public String ACTIVE_FLAG;

@Column
public Long ACC_NO;

@Column
public String COMMENTS;

@Column
public Long PARENT_EMP_NO;

} 
