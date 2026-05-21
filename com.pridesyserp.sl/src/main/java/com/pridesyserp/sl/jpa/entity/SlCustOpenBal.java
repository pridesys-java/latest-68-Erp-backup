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
@Table(name ="SL_CUST_OPEN_BAL") 
public class SlCustOpenBal   extends Model{ 

@Id
@Column(updatable = false)
public Long CUST_OP_NO;

@Column
public Long CUSTOMER_NO;

@Column
public Date OP_DATE;

@Column
public Long BU_NO;

@Column
public Long COST_NO;

@Column
public Long ACC_NO;

@Column
public Double DR;

@Column
public Double CR;

} 
