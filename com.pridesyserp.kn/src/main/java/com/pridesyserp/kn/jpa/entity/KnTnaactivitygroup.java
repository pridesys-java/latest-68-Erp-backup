package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_TNAACTIVITYGROUP")
public class KnTnaactivitygroup extends Model {

    @Id
    @Column(updatable = false)
    public Long TNAACTIVITYGROUP_NO;

    @Column
    public String ACTIVITY_GROUP_NAME;

    @Column
    public Long ORDER_SL;

    @Column
    public String DESCR;

    @Column
    public Long IF_FAB;

    @Column
    public Long IF_ACC;

    @Column
    public Long TNAUSERGROUP_NO;
    
//    @Column
//    public Long IF_FABACC;

    @Transient
    public List<GrTnanotifyuser> GR_TNANOTIFYUSER;


    
    
    //#IMPORT_SECTION#



}
