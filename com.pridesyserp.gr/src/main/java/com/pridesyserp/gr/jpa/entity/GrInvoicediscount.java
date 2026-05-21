package com.pridesyserp.gr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_INVOICEDISCOUNT") 
public class GrInvoicediscount   extends Model{ 

@Id
@Column(updatable = false)
public Long INVOICEDISCOUNT_NO;

@Column
public Long INVOICE_NO;

@Column
public String INVOICEDISCOUNTHEAD_NO;

@Column
public Long DISCOUNT_PCT;

@Column
public Double DISCOUNT_VAL;

} 
