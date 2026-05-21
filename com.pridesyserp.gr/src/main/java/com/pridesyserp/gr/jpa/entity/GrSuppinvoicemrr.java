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
@Table(name ="GR_SUPPINVOICEMRR") 
public class GrSuppinvoicemrr   extends Model{ 

@Id
@Column(updatable = false)
public Long SUPPINVOICEMRR_NO;

@Column
public Long SUPPINVOICEDTL_NO;

@Column
public Long PI_NO;

@Column
public Long TRN_NO;

@Column
public String DESCR;

@Column
public Double DOC_MRR_VALUE;

} 
