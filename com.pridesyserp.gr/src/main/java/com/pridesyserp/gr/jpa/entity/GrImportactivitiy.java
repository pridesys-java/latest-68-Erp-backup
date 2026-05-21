package com.pridesyserp.gr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import java.sql.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_IMPORTACTIVITIY") 
public class GrImportactivitiy   extends Model{ 

@Id
@Column(updatable = false)
public Long IMPORTACTIVITIY_NO;

@Column
public Long IMPORT_NO;

@Column
public Long IMPORTACTIVITYHEAD_NO;

@Column
public Long ALLOCATED_DAY;

@Column
public Date ETA;

@Column
public Date ACTUAL;

@Column
public Long STATUS;

@Column
public String REMARKS;

} 
