package com.pridesyserp.ap.jpa.entity;

import com.pridesyserp.ap.model.ApiJson;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "AP_SUBMENUOBJ")
public class ApSubmenuobj extends Model {

    @Id
    @Column(updatable = false)
    public Long OBJ_NO;

    @Column
    public Long SUBMENU_NO;

    @Column
    public String OBJECT_TYPE;

    @Column
    public String OBJECT_NAME;

    @Column
    public String API_NAME;

//    @Column
//    public String CHILD_IN_JSON;

    @Column
    public String JAVE_URL;

    @Column
    public String API_STATUS;

    @Column
    public Long PARENT_OBJ_NO;

    @Column
    public String API_TYPE;
    
    @Transient
    public List<ApiJson> submenu;
    
    //#IMPORT_SECTION#

}
