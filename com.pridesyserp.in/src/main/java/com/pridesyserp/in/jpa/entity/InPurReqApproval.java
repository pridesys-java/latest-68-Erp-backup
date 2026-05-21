
package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Java
 */
@Entity
@Table(name = "IN_PURREQ_APPROVAL")
public class InPurReqApproval extends Model {

    @Id
    @Column(updatable = false)
    public Long APPROVAL_NO;

    @Column
    public Long PREQ_NO;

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
    public Long COMPANY_NO;

    @Column
    public Long APPSET_TEMPLATE_NO;

    @Column
    public Long MENDATORY_FLAG;

}
