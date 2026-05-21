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
@Table(name ="GR_IMPORTADDICOL") 
public class GrImportaddicol   extends Model{ 

@Id
@Column(updatable = false)
public Long IMPORTADDICOL_NO;

@Column
public Long IMPORT_NO;

@Column
public Long IMPORTADDICOLHEAD_NO;

@Column
public String COL_VALUE;

@Transient
public String COLHEAD_NAME;



} 
