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
@Table(name ="GR_TERMSCONDITION") 
public class GrTermscondition   extends Model{ 

@Id
@Column(updatable = false)
public Long TERMSCONDITION_NO;

@Column
public String TERMSCONDITION_NAME;

@Column
public String DESCRIPTION;

@Column
public Long TRANSACTION_TYPE;

} 
