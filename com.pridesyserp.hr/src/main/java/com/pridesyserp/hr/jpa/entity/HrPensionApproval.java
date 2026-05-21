package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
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
@Table(name = "HR_PENSION_APPROVAL")
public class HrPensionApproval extends Model {

    @Id
    @Column(updatable = false)
    public Long APPROVAL_NO;
    
    @Column
    public Long PENSION_NO;
    
    @Column
    public Long EMP_NO;   

//    @Column
//    public Date APPROVE_DATE;

//    @Column
//    public String APRV_FLAG;

//    @Column
//    public String DESCR;

    @Column
    public Long STATUS_NO;

    @Column
    public String STATUS_NAME;    

    @Column
    public Long APPSET_TEMPLATE_NO;

    @Column
    public Long MENDATORY_FLAG;

//    @Column
//    public Long PENSION_COM_NO;

    @Column
    public Long APP_PROCESSTYPE_NO;

    @Column
    public String JOBTITLE;

    @Column
    public String BU_NAME;

    //#IMPORT_SECTION#
}
