package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="HR_BILL_POL_AMT_SLAB") 
public class HrBillPolAmtSlab   extends Model{ 

@Id
@Column(updatable = false)
public Long BILL_POL_AMT_SLAB_NO;

@Column
public Long BILL_POL_NO;

@Column
public Double RANGE_FROM;

@Column
public Double RANGE_TO;

@Column
public Double AMOUNT;

  
} 
