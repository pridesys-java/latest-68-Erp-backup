package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "HR_APPINFO_COM_MEMBER")
public class HrAppinfoComMember extends Model {

    @Id
    @Column(updatable = false)
    public Long APPINFO_COMMITE_MEMBER_NO;

    @Column
    public Long APPINFO_COM_NO;

    @Column
    public Long EMP_TYPE;

    @Column
    public Long EMP_NO;

    @Column
    public Long MEMBER_TYPE;

    @Column
    public String EMP_NAME;

    @Column
    public String JOBTITLE;

    @Column
    public String BU_NAME;

    @Column
    public Long FROM_APP_SL_NO;

    @Column
    public Long TO_APP_SL_NO;
}
