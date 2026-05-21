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
@Table(name ="SL_DOCNAME_SETUP") 
public class SlDocnameSetup   extends Model{ 

@Id
@Column(updatable = false)
public Long SL_NO;

@Column
public String DOC_REF_ID;

@Column
public String DOC_NAME;

@Column
public Double DOC_QTY;

@Column
public Long REPORT_SL_NO;

@Column
public Long ACTIVE_STAT;

@Column
public Double ORGINAL_QTY;

} 
