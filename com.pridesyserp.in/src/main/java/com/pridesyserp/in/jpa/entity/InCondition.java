package com.pridesyserp.in.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="IN_CONDITION") 
public class InCondition   extends Model{ 

@Column
public String CONDITION_NAME;

@Column
public String CONDITION_ID;

@Id
@Column(updatable = false)
public Long CONDITION_NO;

} 
