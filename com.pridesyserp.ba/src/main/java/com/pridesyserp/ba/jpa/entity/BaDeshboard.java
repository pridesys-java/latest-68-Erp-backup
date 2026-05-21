package com.pridesyserp.ba.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="BA_DESHBOARD") 
public class BaDeshboard   extends Model{ 

@Id
@Column(updatable = false)
public Long BOARD_NO;

@TableId
@Column(updatable = false)
public String BOARD_ID;

@Column
public String BOARD_NAME;

@Column
public String BOARD_TITLE;

@Column
public String BOARD_TYPE;

@Column
public Long ACTIVE_STAT;


} 
