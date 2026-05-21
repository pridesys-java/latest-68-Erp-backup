package com.pridesyserp.rnd.model;
import com.pridesyserp.core.model.DbModel; 
import javax.persistence.Column; 
import javax.persistence.Entity; 
import javax.persistence.Id; 
import javax.persistence.Table; 
import java.sql.Date; 
import javax.validation.constraints.*; 

@Entity
@Table(name ="SA_MENU") 
public class SaMenu   extends  DbModel{ 

@NotNull(message = "+MENU_NO+ not blank") @Id
@Column(unique = true ,updatable = false)
public Long MENU_NO
@Column
public String MENU_ID
@Column
public String MENU_NAME
@Column
public String DESCR
@Column
public Long PARENT_MENU_NO
@Column
public Long SL_NO
@Column
public Long ACTIVE_STAT
@Column
public Long COMPANY_NO
@Column
public Long SS_CREATOR
@Column
public String SS_CREATED_ON
@Column
public Long SS_MODIFIER
@Column
public String SS_MODIFIED_ON
@Column
public Long SS_IS_DELETED
@Column
public Long SS_IS_UPLOADED
@Column
public String SS_UPLOADED_ON
@Column
public Long SS_OG_NO
@Column
public String MENU_NAME_NLS
@Column
public Long APPS_FLAG
@Column
public Long PHP_FLAG
@Column
public String SUBMENU_ICON
@Column
public String WEB_ERP_FLAG
} 
