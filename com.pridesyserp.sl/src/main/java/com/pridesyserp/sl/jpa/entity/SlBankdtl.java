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
@Table(name ="SL_BANKDTL") 
public class SlBankdtl   extends Model{ 

@Id
@Column(updatable = false)
public Long BANKDTL_NO;

@Column
public Long BANK_NO;

@Column
public Long ACC_NO;

@Column
public String BANK_ACC_NO;

@Column
public String BANK_ACC_TYPE;

@Column
public Long SALES_ACC_NO;

@Column
public Long CHECK_BOOK;

@Column
public Long LC_ADVISING;

} 
