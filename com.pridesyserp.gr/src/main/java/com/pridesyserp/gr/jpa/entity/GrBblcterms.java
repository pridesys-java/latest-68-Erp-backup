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
@Table(name ="GR_BBLCTERMS") 
public class GrBblcterms   extends Model{ 

@Id
@Column(updatable = false)
public Long BBLCTERMS_NO;

@Column
public String DESCRIPTION;

@Column
public Long BBLC_NO;

@Column
public Long TERMSCONDITION_NO;

} 
