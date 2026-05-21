package com.pridesyserp.sa.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="SA_USER") 
public class SaUser   extends Model{ 

@Id
@Column(updatable = false)
public Long USER_NO;

@TableId
@Column(updatable = false)
public String USER_ID;

@Column
public String USER_NAME;

@Column
public String USER_PWD;

@Column
public String SECURITY_QUES1;

@Column
public String SECURITY_ANS1;

@Column
public String SECURITY_QUES2;

@Column
public String SECURITY_ANS2;

@Column
public Date ACTIVE_FROM;

@Column
public Date ACTIVE_TO;

@Column
public String DESCRIPTION;

@Column
public Number AUTH_TYPE;

@Column
public Long INT_EMP_NO;

@Column
public Long EXT_EMP_NO;

@Column
public Long ACTIVE_STAT;

@Column
public Long NLS_FLAG;

@Column
public String PAGE_SIZE;

@Column
public String THEME;

} 
