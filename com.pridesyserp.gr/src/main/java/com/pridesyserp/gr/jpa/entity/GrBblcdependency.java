package com.pridesyserp.gr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_BBLCDEPENDENCY") 
public class GrBblcdependency   extends Model{ 

@Id
@Column(updatable = false)
public Long BBLCDEPENDENCY_NO;

@Column
public Long BBLC_NO;

@Column
public Long BUYER_NO;

@Column
public Double BBLC_USED_VALUE;

@Column
public Long CONTRACT_NO;

@Column
public Double ALLOCATE_VALUE;

@Column
public Double PRE_USED_VALUE;

@Column
public Double PENDING_VALUE;

@Column
public Double LC_MAX_USES_PCT;

} 
