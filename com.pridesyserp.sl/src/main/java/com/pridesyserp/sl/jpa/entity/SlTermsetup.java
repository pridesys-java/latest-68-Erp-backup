package com.pridesyserp.sl.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="SL_TERMSETUP") 
public class SlTermsetup   extends Model{ 

@Id
@Column(updatable = false)
public Long TERM_NO;

@Column
public String TNAME;

@Column
public String DESCRIPTION;

} 
