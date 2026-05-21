package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Asif Ahmed on April 21, 2022
 */
@Entity
@Table(name = "HR_BILL_ALLOW_DED_XL_UPLOAD")
public class HrBillAllowDedXlUpload extends Model {

    @Id
    @Column(updatable = false)
    public Long BILL_ALLOW_DED_XL_UPLOAD_NO;

    @Column
    public Long UPLOAD_NO;

    @Column
    public String EMPLOYEE_ID;

    @Column
    public Double NO_OF_DAY;

    @Column
    public Double NO_OF_HOUR;

    @Column
    public Double RATE;

    @Column
    public Double AMOUNT;

    @Column
    public Double REV_STAMP;

}
