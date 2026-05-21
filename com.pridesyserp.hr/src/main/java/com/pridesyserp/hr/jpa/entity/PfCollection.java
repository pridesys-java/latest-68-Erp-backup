
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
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
@Table(name = "PF_COLLECTION")
public class PfCollection extends Model{
    @Id
    @Column(updatable = false)
    public Long COLLECTION_NO;

    @Column
    @TableId
    public String COLLECTION_ID;

    @Column
    public Long EMP_NO;

    @Column
    public Long PERIOD_NO;

    @Column
    public Date COLLECTION_DATE;

    @Column
    public Long COLLECTION_TYPE;

    @Column
    public Long COLLECTION_AMT;

    @Column
    public String CHEQUE_NO;

    @Column
    public Date CHEQUE_DATE;

    @Column
    public String REMARKS;
}
