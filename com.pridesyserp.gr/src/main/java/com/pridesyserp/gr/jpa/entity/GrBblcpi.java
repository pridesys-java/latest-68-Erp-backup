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
@Table(name ="GR_BBLCPI") 
public class GrBblcpi   extends Model{ 

@Id
@Column(updatable = false)
public Long BBLCPI_NO;

@Column
public Long BBLC_NO;

@Column
public Long BBLC_AMANDMENT_ID;

@Column
public Long PI_NO;

@Column
public Double PI_VALUE;

@Column
public String NOTE;

@Column
public Date PI_DATE;

@Column
public String HS_CODE;

} 
