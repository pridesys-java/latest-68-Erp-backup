package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="BM_LETTER") 
public class BmLetter   extends Model{ 

@Id
@NotNull
 @Column(updatable = false)
public Long LETTER_NO;

@Column
public String LETTER_REF_NO;

@Column
public String SUBJ;

@Column
public String BODY;

@Column
public Long ISSUED_BY;

@Column
public String LETTER_TO;

@Column
public Date LETTER_DATE;

@Column
public String MODEULE_NAME;

@Column
public Long FILE_NO;

@Column
public Long FILE_SIZE;

@Column
public String FILE_NAME;

@Column
public String FILE_EXT;

@Column
public Long LETTER_TYPE;

@Column
public String CLOSING_TAG;

@Column
public Long ISSUED_BY_JOBTITLE;

@Column
public Long ISSUED_BY_BU;

@Column
public String FOOT_NOTES;

@Column
public Long EMP_NO;

@Column
public String LETTER_CC;

@Column
public Long BU_NO;
       


} 
