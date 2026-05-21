package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
/**
 *
 * @author Asif Ahmed on April 07, 2022
 */
@Entity
@Table(name = "HR_ELEMENT_EXCEPTION")
public class HrElementException extends Model {

    @Id
    @Column(updatable = false)
    public Long ELEMENT_EXCEPTION_NO;

    @Column
    public String ELEMENT_EXCEPTION_ID;

    @Column
    public Long EXCP_ELEMENT_NO;

    @Column
    public Long EXCP_COMPANY_NO;

    @Column
    public Long EXCP_JOB_LOC_NO;

    @Column
    public Long EXCP_HR_TYPE_NO;

    @Column
    public Long EXCP_JOB_TYPE_NO;

    @Column
    public Long EXCP_EMP_TYPE_NO;

    @Column
    public Long EXCP_BU_NO;

    @Column
    public Long EXCP_JOBTITLE_NO;

    @Column
    public Long EXCP_EMP_NO;

    @Column
    public Long INSERT_WITH_ZERO_FLG;

//    @Transient
//    public String EMP_NAME_ID;

}
