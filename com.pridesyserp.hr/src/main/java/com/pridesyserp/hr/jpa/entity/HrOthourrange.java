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
@Table(name ="HR_OTHOURRANGE") 
public class HrOthourrange   extends Model{ 

@Id
@Column(updatable = false)
public Long OTHOURRANGE_NO;

//@TableId
@Column
public String OTHOURRANGE_ID;

@Column
public Long START_HOUR;

@Column
public Long END_HOUR;

@Column
public Long STATUS_FLAG;

@Column
public Long INACTIVE_STAT;

@Column
public String COLOR_LEGEND;

} 
