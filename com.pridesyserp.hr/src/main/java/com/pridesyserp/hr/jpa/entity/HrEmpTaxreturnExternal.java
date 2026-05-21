package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "HR_EMP_TAXRETURN_EXTERNAL")
public class HrEmpTaxreturnExternal extends Model {

    @Id
    @Column(updatable = false)
    public Long EMP_TAXRETURN_EXTERNAL_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String EMP_NAME;

    @Column
    public String EMP_ID;

    @Column
    public String JOBTITLE;

    @Column
    public String TIN_NO;

    @Column
    public String TAXRETURN_SERIAL;

    @Column
    public Date TAXRETURN_DATE;

    @Column
    public String REMARKS;

    @Column
    public Long PERIOD_NO;

    @Column
    public Long BU_NO;

}
