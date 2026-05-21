package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import java.util.List;
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="SA_UNION") 
public class HrSaUnion   extends Model{ 

@Id
@Column(updatable = false)
public Long UNION_NO;

@TableId
@Column(updatable = false)
public String UNION_ID;

@Column
public String UNION_NAME;

@Column
public String NLS_UNION_NAME;

@Column
public String REMARKS;

@Column
public Long THANA_NO;

@Column
public Long SL_NO;

@Column
public Long OLD_THANA_NO;
@Transient
 public List<HrSaVillage> DTL_VILLAGE_LIST;

} 
