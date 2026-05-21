
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import java.sql.Clob;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "HR_LOANADVOFF_ORDER")
public class HrLoanadvoffOrder extends Model{

    @Id
    @Column(updatable = false)
    public Long LOANADVOFF_ORDER_NO;

    @Column
    @TableId
    public String LOANADVOFF_ORDER_ID;

    @Column
    public Date LOANADVOFF_DATE;

    @Column
    public String LOANADVOFF_FILE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String DESCR;

    @Column
    public String LOANADVOFF_STAT;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public Long APPROVED_BY_EMP_NO;

    @Column
    public Date APPROVED_BY_EMP_NO_DATE;

    @Column
    public Long ELEMENT_NO;

    @Column
    public String STATUS_NAME;

    @Column
    public Long SEND_APPROVAL;

    @Column
    public String HEADER;

    @Column
    public String BODY;

    @Column
    public String FOOTER;
    
    @Transient
    public List<HrLoanadvoffOrderDtl> DTL_LIST;
}
