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
@Table(name ="GR_IMPORTADDICOLHEAD") 
public class GrImportaddicolhead   extends Model{ 

@Id
@Column(updatable = false)
public Long IMPORTADDICOLHEAD_NO;

@TableId
@Column(updatable = false)
public String IMPORTADDICOLHEAD_ID;

@Column
public String COLHEAD_NAME;




} 
