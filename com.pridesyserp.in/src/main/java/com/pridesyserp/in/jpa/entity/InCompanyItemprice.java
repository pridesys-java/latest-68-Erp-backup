package com.pridesyserp.in.jpa.entity;
import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="IN_COMPANY_ITEMPRICE") 
public class InCompanyItemprice   extends Model{ 

@Id
@Column(updatable = false)
public Long PRICE_NO;

@Column
public Long ITEM_NO;

@Column
public Double PRICE;

@Column
public Long S_CREATOR;

@Column
public Long SUB_CUSTTYPE_OF;

@Column
public Long REF_COMPANY_NO;
@Transient
public String ITEM_NAME;

} 
