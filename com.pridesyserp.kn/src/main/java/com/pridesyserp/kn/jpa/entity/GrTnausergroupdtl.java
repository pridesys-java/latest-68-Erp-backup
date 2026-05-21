package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_TNAUSERGROUPDTL")
public class GrTnausergroupdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long TNAUSERGROUPDTL_NO;

    @Column
    public Long TNAUSERGROUP_NO;

    @Column
    public Long EMP_NO;

    @Transient
    public List<GrUserBuyer> GR_USER_BUYER;

    //#IMPORT_SECTION#
}
