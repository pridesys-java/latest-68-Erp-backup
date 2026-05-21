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
@Table(name ="IN_PAYMENT_ADJ_BILL_DIST") 
public class InPaymentAdjBillDist   extends Model{ 

@Id
@Column(updatable = false)
public Long DIST_NO;

@Column
public Long BILL_NO;

@Column
public Long ADJ_NO;

@Column
public Long PAY_NO;

@Column
public Double AMT;

@Column
public Date DIST_DATE;

@Column
public Long CUR_NO;

@Column
public Double EXCHANGE_RATE;

@Column
public Long WO_NO;

@Column
public Long BU_NO;

} 
