package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
/**
 *
 * @author Asif Ahmed on April 18, 2022
 */
@Entity
@Table(name = "HR_PENSION_NOMINEE")
public class HrPensionNominee extends Model {

    @Id
    @Column(updatable = false)
    public Long PENSION_NOMINEE_NO;

    @Column
    public Long PENSION_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String NOMINEE_NAME;

    @Column
    public Long RELATIONSHIP_NO;

    @Column
    public Long NOMINEE_PER;

    @Column
    public String CONTACT_NO;

    @Column
    public String PRESENT_ARDDRESS;

    @Column
    public String PERMANENT_ARDDRESS;

}
