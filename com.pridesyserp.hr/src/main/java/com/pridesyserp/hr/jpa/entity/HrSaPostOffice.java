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
@Table(name ="SA_POST_OFFICE") 
public class HrSaPostOffice   extends Model{ 

@Id
@Column(updatable = false)
public Long POST_OFFICE_NO;

@TableId
@Column(updatable = false)
public String POST_OFFICE_ID;

@Column
public String POST_OFFICE_NAME;

@Column
public String NLS_POST_OFFICE_NAME;

@Column
public Long THANA_NO;

@Column
public String REMARKS;

@Column
public Long SL_NO;

} 
