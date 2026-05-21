package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "SA_APPSETDTL")
public class SaAppsetdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long APPSETDTL_NO;

    @Column
    public Long APPSET_NO;

    @Column
    public String TASK_NAME;

    @Column
    public Double STATUS_NO;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public Long SCHEDULE_FLAG;

    @Column
    public Double REVISE_STATUS_NO;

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

    @Column
    public String SIGNATURE_HEAD;

    @Column
    public Long DEVHEAD_CHANGE_FLAG;

    @Column
    public Long DEV_CHANGE_FLAG;

    @Column
    public Long QC_CHANGE_FLAG;

    @Column
    public Long SIGNATURE_SERIAL;
    
    @Transient
    public List<SaAppPrivilege> SaAppPrivilege;
    
    @Transient
    public List<SaAppuser> SaAppuser;
    
}
