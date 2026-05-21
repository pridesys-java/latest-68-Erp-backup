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
@Table(name ="HR_SERVICEAPRV_DTL") 
public class HrServiceaprvDtl   extends Model{ 

 @Id
@Column(updatable = false)
public Long SERVICEAPRVDTL_NO;

@Column
public Long SERVICEAPRV_NO;

@NotNull
@Column
public String TASK_NAME;

@NotNull
@Column
public Double STATUS_NO;

@NotNull
@Column
public Double NEXT_STATUS_NO;

@Column
public Long SCHEDULE_FLAG;

@Column
public Long REVISE_STATUS_NO;

@Column
public Long CAN_EDIT_UPTO_STATUS;

@Column
public Long CAN_OPEN_LC_AFTER_STATUS;

@Column
public Long SIGNATURE_TYPE_NO;

@Column
public Long IF_DIGITAL_SIGNATURE;

@Column
public Long IF_INITIATOR_DEPT_APP;

@Column
public String TASK_TYPE;



 @Transient
    public List<HrServiceUser>  DTL_LIST;
} 
