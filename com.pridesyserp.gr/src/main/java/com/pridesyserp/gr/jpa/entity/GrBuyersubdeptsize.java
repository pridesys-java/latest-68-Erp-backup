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
@Table(name = "GR_BUYERSUBDEPTSIZE")
public class GrBuyersubdeptsize extends Model {

    @Id
    @Column
    public Long BUYERSUBDEPTSIZE_NO;

    @Column
    public Long BUYERSUBDEPT_NO;

    @Column
    public String GMT_SIZE;

    @Column
    public Long ORDER_SL;

    @Column
    public String COMPUTER_SIZE;

    //#IMPORT_SECTION#
}
