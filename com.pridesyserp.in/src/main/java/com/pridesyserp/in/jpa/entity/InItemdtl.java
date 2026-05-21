package com.pridesyserp.in.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="IN_ITEMDTL") 
public class InItemdtl   extends Model{ 

@Id
@Column(updatable = false)
public Long ITEMDTL_NO;

@Column
public Long ITEM_NO;

@Column
public Long REF_ITEM_NO;

@Column
public String REMARKS;

@Transient
public String ITEM_NAME;

@Transient
public String UOM_NAME;

@Transient
public String ITEM_ID;



} 
