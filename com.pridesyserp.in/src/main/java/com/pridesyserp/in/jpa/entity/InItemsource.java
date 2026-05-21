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
@Table(name ="IN_ITEMSOURCE") 
public class InItemsource   extends Model{ 

@Id
@Column(updatable = false)
public Long SOURCE_NO;

@Column
public Long SOURCE_TYPE_NO;

@Column
public String SOURCE_TYPE;

@Column
public Long ITEM_NO;

} 
