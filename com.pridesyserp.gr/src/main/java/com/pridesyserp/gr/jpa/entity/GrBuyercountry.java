package com.pridesyserp.gr.jpa.entity;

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
@Table(name = "GR_BUYERCOUNTRY")
public class GrBuyercountry extends Model {

    @Id
    @Column
    public Long BUYERCOUNTRY_NO;

    @Column
    public Long BUYER_NO;

    @Column
    public Long COUNTRY_NO;

    @Column
    public Long CUTTOFF_ID;

    @Column
    public String COUNTRY_CODE;

    @Column
    public String ADDRESS;

    @Column
    public Long PORT_NO;

    @Column
    public String SHIPPING_MARK;

    @Column
    public String CONSINEE_ADDRESS;

    @Column
    public String CARGO_SHIP_ADDRESS;

    //#IMPORT_SECTION#
}
