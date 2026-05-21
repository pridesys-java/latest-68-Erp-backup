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
@Table(name = "GR_BUYERSUBDEPT")
public class GrBuyersubdept extends Model {

    @Id
    @Column
    public Long BUYERSUBDEPT_NO;

    @Column
    public Long BUYERDEPT_NO;

    @Column
    public String DEPT_CODE;

    //#IMPORT_SECTION#
}
