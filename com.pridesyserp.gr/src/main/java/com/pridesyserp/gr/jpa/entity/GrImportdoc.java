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
@Table(name ="GR_IMPORTDOC") 
public class GrImportdoc   extends Model{ 

@Id
@Column(updatable = false)
public Long IMPORTDOC_NO;

@Column
public Long IMPORT_NO;

@Column
public Long IMPORTACTIVITY_NO;

@Column
public Date ACTUAL;

@Column
public Long DOC_STATUS;

@Column
public Date SENT_DATE;

@Column
public String REMARKS;

@Column
public Date RCV_DATE;

@Transient
public String ACTIVITY_NAME;

@Transient
public String STATUS;

} 
