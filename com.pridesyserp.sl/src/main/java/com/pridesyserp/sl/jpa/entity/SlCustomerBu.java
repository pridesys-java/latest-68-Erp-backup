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
@Table(name ="SL_CUSTOMER_BU") 
public class SlCustomerBu   extends Model{ 

@Id
@Column(updatable = false)
public Long CUST_BU_NO;

@Column
public Long CUSTOMER_NO;

@Column
public Long BU_NO;

@Column
public Long CREDIT_ALLOW;

} 
