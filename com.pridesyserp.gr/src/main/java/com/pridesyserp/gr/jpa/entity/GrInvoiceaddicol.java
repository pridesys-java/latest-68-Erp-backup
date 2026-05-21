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
@Table(name ="GR_INVOICEADDICOL") 
public class GrInvoiceaddicol   extends Model{ 

@Id
@Column(updatable = false)
public Long INVADDICOL_NO;

@Column
public Long INVOICEADDICOLHEAD_NO;

@Column
public String COL_VALUE;

@Column
public Long INVOICE_NO;

} 
