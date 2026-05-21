package com.pridesyserp.gr.jpa.entity;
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
@Table(name ="GR_IMPORTPI") 
public class GrImportpi   extends Model{ 

@Id
@Column(updatable = false)
public Long IMPORTPI_NO;

@Column
public Long IMPORT_NO;

@Column
public Long PI_NO;

@Column
public Double SHIPED_VALUE;

@Column
public String REMARKS;

@Column
public Double DISCOUNT_AMT;

@Transient
public Double PENDING_VAL;

@Transient
public String PI_ID;

@Transient
public String SYMBOL;

@Transient
public Double BALANCE;

@Transient
public String BBLC_ID;

@Transient
public Double CNT_TOTAL;

@Transient
public Date PI_DATE;


} 
