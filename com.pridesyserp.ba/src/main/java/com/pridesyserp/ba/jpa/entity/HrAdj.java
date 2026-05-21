package com.pridesyserp.ba.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="HR_ADJ") 
public class HrAdj   extends Model{ 

@Id
@Column(updatable = false)
public Long ADJ_NO;

@Column
public Date ADJ_DATE;

@Column
public String DESCR;

@Column
public String TRAN_ID;

} 
