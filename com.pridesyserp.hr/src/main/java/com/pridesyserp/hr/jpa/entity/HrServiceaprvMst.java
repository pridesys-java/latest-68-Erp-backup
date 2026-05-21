package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SERVICEAPRV_MST")
public class HrServiceaprvMst extends Model {

   @Id
 @Column(updatable = false)
    public Long SERVICEAPRV_NO;

    @Column
    public Long BU_NO;

    @Column
    public String SUBMENU_ID;

    @Column
    public Long ORDER_SL;

    @Column
    public Long START_STATUS_NO;

    @Column
    public Long LAST_STATUS_NO;

    @Column
    public Long APPLIED_TO;

    @Column
    public Long APP_PROCESSTYPE_NO;

    @Column
    public Long USER_PERMISSION_TYPE;

    @Transient
    public List<HrServiceaprvDtl> DTL_LIST;
    
    @Transient
    public String COMPANY_NAME;
    @Transient
    public String BU_NAME;
    @Transient
    public String EMP_NAME;
       @Transient
    public String SUBMENU_NAME_USER;
       

     @Transient
     public Long SERVICEAPRVDTL_NO;


}
