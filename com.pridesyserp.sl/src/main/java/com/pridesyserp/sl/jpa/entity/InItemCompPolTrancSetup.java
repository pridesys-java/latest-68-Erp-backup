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
@Table(name ="IN_ITEM_COMP_POL_TRANC_SETUP") 
public class InItemCompPolTrancSetup   extends Model{ 

@Id
@Column(updatable = false)
public Long COMP_POL_TRANC_NO;

@Column
public String ITEM_TYPE;

@Column
public Long TRNTYPE_NO;

@Column
public Date ST_DATE;

@Column
public Date END_DATE;

@Column
public Long SALES_TYPE_NO;

} 
