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
@Table(name ="SA_VILLAGE") 
public class HrSaVillage   extends Model{ 

@Id
@Column(updatable = false)
public Long VILLAGE_NO;

@TableId
@Column(updatable = false)
public String VILLAGE_ID;

@Column
public String VILLAGE_NAME;

@Column
public String NLS_VILLAGE_NAME;

@Column
public Long POST_OFFICE_NO;

@Column
public Long UNION_NO;

@Column
public String REMARKS;

@Column
public Long SL_NO;

} 
