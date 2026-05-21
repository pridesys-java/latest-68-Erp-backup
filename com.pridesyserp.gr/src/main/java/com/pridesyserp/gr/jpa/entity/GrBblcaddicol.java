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
@Table(name ="GR_BBLCADDICOL") 
public class GrBblcaddicol   extends Model{ 

@Id
@Column(updatable = false)
public Long BBLCADDICOL_NO;

@Column
public Long BBLCADDICOLHEAD_NO;

@Column
public String COL_VALUE;

@Column
public Long BBLC_NO;

} 
