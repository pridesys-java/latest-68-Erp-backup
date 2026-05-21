package com.pridesyserp.in.jpa.entity;
import com.pridesyserp.core.model.Model; 
import java.sql.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="IN_REQDTL_SRL") 
public class InReqdtlSrl   extends Model{ 

@Id
@Column(updatable = false)
public Long REQD_SRL_NO;

@Column
public Long REQDTL_NO;

@Column
public String BATCH_NO;

@Column
public Long STRT_SRL_NO;

@Column
public String STRT_SRL;

@Column
public Long END_SRL_NO;

@Column
public String END_SRL;

@Column
public Double QTY;

@Column
public Double SRL_COUNT;

@Column
public Long BATCHGROUP_NO;

@Column
public Date EXPECTED_DATE;

@Column
public String LOCATION_DESCRIPTION;

@Column
public Long LOCATION_NO;

@Column
public String ROLE;

@Column
public String FALL_POINT;

@Column
public Double WIDTH;

@Column
public String SHADE;

@Column
public Double PATTERN;

@Column
public String SHRINKAGE;

@Column
public String COL1;

@Column
public String COL2;

@Column
public String COL3;

@Column
public String COL4;

@Column
public String COL5;

@Column
public String COL6;

@Column
public String COL7;

@Column
public String COL8;

@Column
public String COL9;

@Column
public String COL10;

} 
