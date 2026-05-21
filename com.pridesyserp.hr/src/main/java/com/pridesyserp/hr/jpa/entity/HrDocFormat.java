package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="HR_DOC_FORMAT") 
public class HrDocFormat   extends Model{ 

@Id
@Column(updatable = false)
public Long DOC_FORMAT_NO;

@TableId
@Column(updatable = false)
public String DOC_FORMAT_ID;

@Column
public String FORMAT_NAME;

@Column
public String NLS_FORMAT_NAME;

} 
