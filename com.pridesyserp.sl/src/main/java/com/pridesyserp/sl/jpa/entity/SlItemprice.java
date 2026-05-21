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
@Table(name ="SL_ITEMPRICE") 
public class SlItemprice   extends Model{ 

@Id
@Column(updatable = false)
public Long ITEMWISEPRICE_NO;

@Column
public Long ITEM_NO;

@Column
public Double CASH_PRICE;

@Column
public Double CREDIT_PRICE;

@Column
public Long FROM_QNTY_DISC;

@Column
public Long TO_QNTY_DISC;

@Column
public String DISCOUNT_TYPE;

@Column
public Double DISCOUNT_AMOUNT;

@Column
public Long DISCOUNT_PERSCENT;

@Column
public Double INST_PRICE;

@Column
public Double AIT_AMOUNT;

@Column
public Double AIT_PERSCENT;

@Column
public Double VAT_AMOUNT;

@Column
public Double VAT_PERSCENT;

@Column
public Double OTHERS_AMOUNT;

@Column
public Double OTHERS_PERSCENT;

@Column
public String DISCOUNT_ON;

@Column
public Double LOAN_PRICE;

} 
