package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_SUPINQUIRYITEM")
public class GrSupinquiryitem extends Model {

    @Id
    @Column(updatable = false)
    public Long SUPINQUIRYITEM_NO;

    @Column
    public Long SUPINQUIRY_NO;

    @Column
    public Long ORDERFAB_NO;

    @Column
    public Long ORDERACC_NO;

    @Column
    public Long ORDERFABYARN_NO;

    @Column
    public Double WASTAGE_PCT;

    @Column
    public Double UNIT_CONSUM;

    @Column
    public String GRP_TYPE;

    @Transient
    public List<GrSupinquiryorder> GR_SUPINQUIRYORDER;

    @Transient
    public List<GrSupinquiryfab> GR_SUPINQUIRYFAB;

    @Transient
    public List<GrSupinquiryacc> GR_SUPINQUIRYACC;

    //#IMPORT_SECTION#
}
