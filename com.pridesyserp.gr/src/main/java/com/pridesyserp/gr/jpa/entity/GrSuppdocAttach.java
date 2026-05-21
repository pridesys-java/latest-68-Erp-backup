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
@Table(name ="GR_SUPPDOC_ATTACH") 
public class GrSuppdocAttach   extends Model{ 

@Id
@Column(updatable = false)
public Long SUPPDOC_ATTACH_NO;

@TableId
@Column(updatable = false)
public String SUPPDOC_ATTACH_ID;

@Column
public Long SUPPDOC_NO;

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

@Column
public Long SL_NO;

} 
