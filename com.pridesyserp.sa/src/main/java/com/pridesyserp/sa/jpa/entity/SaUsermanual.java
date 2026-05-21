package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_USERMANUAL")
public class SaUsermanual extends Model {

    @Id
    @Column(updatable = false)
    public Long USERMANUAL_NO;

    @Column
    public Long SUBMENU_NO;

    @Column
    public Long MENU_NO;

    @Column
    public String OBJECT_TYPE;

    @Column
    public Long PARA_SUBMENU_NO;

    @Column
    public String VERSION_NO;

    @Column
    public Long ACTIVE_FLAG;

    @Column
    public String MANUAL_CONTENTS;

}
