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
@Table(name ="GR_BBLCADDICOLHEAD") 
public class GrBblcaddicolhead   extends Model{ 

@Id
@Column(updatable = false)
public Long BBLCADDICOLHEAD_NO;

@TableId
@Column(updatable = false)
public String BBLCADDICOLHEAD_ID;

@Column
public String COLHEAD_NAME;

} 
