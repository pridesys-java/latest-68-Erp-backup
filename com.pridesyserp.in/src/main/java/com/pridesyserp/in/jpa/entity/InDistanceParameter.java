package com.pridesyserp.in.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="IN_DISTANCE_PARAMETER") 
public class InDistanceParameter   extends Model{ 

@Id
@Column(updatable = false)
public Long DISTANCE_NO;

@TableId
@Column(updatable = false)
public String DISTANCE_ID;

@Column
public Long CATEGORY_NO;

@Column
public String FIELD_NAME;

@Column
public Long ACTIVE_STAT;

} 
