package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_LOC")
public class SaLoc extends Model {

    @Id
    @Column(updatable = false)
    public Long LOC_NO;

    @Column
    public Long BU_NO;

    @Column
    public String LOC_TYPE;

    @Column
    public Long CLINICAL_FLAG;

    @Column
    public Long STRTYPE_NO;

    @Column
    public Long MAIN_STORE;

    @Column
    public Long PACK_STORE;

    @Column
    public Long REPORT_SL_NO;

    @Column
    public Long STORE_GROUP_NO;

    @Column
    public Long TRN_DELAY_DAY;

    @Column
    public Long MC_SALES_FLAG;

    @Column
    public Long FOC_STORE;

    @Column
    public Long WIP_STORE;

    @Column
    public String QTY_FORMAT;

    @Column
    public Long EMP_NO;

    @Column
    public Long FIXED_ASSET_FLAG;

    @Column
    public Long VIRTUAL_STORE_NO;
    
    @Transient
    public String BU_NAME;

    @Transient
    public String VIRTUAL_STORE_NAME;

    @Transient
    public String BU_LOC;

    @Transient
    public String STRTYPE_NAME;

    @Transient
    public List<InStoreuser> DTL_LIST;

    @Transient
    public List<InStoreGroup> DTL_GROUP_LIST;

    @Transient
    public List<InStoreuser> DTL_EMPLOYEE_LIST;
    
    @Transient
    public List<InReqStoreuser> IN_REQSTOREUSER;
    
    @Transient
    public List<InReqStoreuser> IN_REQSTOREUSER_EMP;

    @Transient
    public String STORE_TYPE;

}
