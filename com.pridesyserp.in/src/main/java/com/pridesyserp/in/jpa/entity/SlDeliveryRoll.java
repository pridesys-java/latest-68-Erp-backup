package com.pridesyserp.in.jpa.entity;
import com.pridesyserp.core.model.Model; 
import java.sql.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="SL_DELIVERY_ROLL") 
public class SlDeliveryRoll   extends Model{ 

@Id
@Column(updatable = false)
public Long CHALLANROLL_NO;

@Column
public Long CHALLANDTL_NO;

@Column
public String ROLL_NO;

@Column
public Double QTY;

@Column
public String LOCATION_DESC;

@Column
public Date EXP_DATE;

@Column
public Double WIDTH;

@Column
public String SHADE;

@Column
public String FALL_POINT;

@Column
public String COLOR;

@Column
public Long PROGRAM_NO;

@Column
public String PROD_TYPE;

@Column
public Long REF_CHALLANROLL_NO;

} 
