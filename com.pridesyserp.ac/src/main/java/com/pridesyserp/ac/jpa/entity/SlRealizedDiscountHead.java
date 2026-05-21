package com.pridesyserp.ac.jpa.entity;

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
@Table(name = "SL_REALIZED_DISCOUNT_HEAD")
public class SlRealizedDiscountHead extends Model {

    @Id
    @Column
    public Long DISCOUNT_NO;

    @Column
    public String DISCOUNT_NAME;

    @Column
    public Long ORDER_SL;

    //#IMPORT_SECTION#
}
