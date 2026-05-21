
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
@Table(name = "HR_LOANADVREQ_APPROVAL")
public class HrLoanadvreqApproval extends Model{
    
    @Id
    @Column(updatable = false)
    public Long APPROVAL_NO;

    @Column
    public Long LOANADVREQ_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Date APPROVE_DATE;

    @Column
    public String APRV_FLAG;

    @Column
    public String DESCR;

    @Column
    public Long STATUS_NO;
    
    @Column
    public String STATUS_NAME;
    
    @Column
    public Long APPSET_TEMPLATE_NO;
    
    @Column
    public Long MENDATORY_FLAG;
    
    @Column
    public Long LOANADVREQ_COM_NO;
    
    @Column
    public String JOBTITLE;
    
    @Column
    public String BU_NAME;


    //#IMPORT_SECTION#

}
