package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_ROLEDTL")
public class SaRoledtl extends Model {

    @Id
    @Column(updatable = false)
    public Long ROLEDTL_NO;

    @Column
    public Long ROLE_NO;

    @Column
    public Long SUBMENU_NO;

    @Column
    public Long CAN_VIEW;

    @Column
    public Long CAN_MODIFY;

    @Column
    public Long CAN_REMOVE;

    @Column
    public Long CAN_CREATE;

    @Column
    public Long HIDE_FROM_MENU;

    @Transient
    public String SUBMENU_NAME;

}
