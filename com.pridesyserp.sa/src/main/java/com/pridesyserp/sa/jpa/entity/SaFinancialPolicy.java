
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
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
@Table(name = "SA_FINANCIAL_POLICY")
public class SaFinancialPolicy extends Model{

    @Id
    @Column(updatable = false)
    public Long FINANCIAL_NO;
    
    @Column
    public String POLICY_NAME;

    @Column
    public String DESCR;
    
    @Transient
    public List<SaFinancialPolicyDtl> DTL_LIST;
    
}
