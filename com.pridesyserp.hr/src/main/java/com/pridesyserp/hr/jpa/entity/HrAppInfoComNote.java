package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author masum
 */
@Entity
@Table(name = "HR_APPINFO_COM")
public class HrAppInfoComNote extends Model {

    @Id
    @Column(updatable = false)
    public Long APPINFO_COM_NO;

    @TableId
    @Column
    public String APPINFO_COM_ID;

    @Column
    public Date APPINFO_COM_DATE;

    @Column
    public Long JOBNOTICEDTL_NO;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public String APPINFO_COM_STAT;

    @Column
    public String STATUS_NAME;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public String HEADER;

    @Column
    public String BODY;

    @Column
    public String FOOTER;

}
