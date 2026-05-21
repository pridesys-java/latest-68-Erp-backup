package com.pridesyserp.gr.jpa.entity;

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
@Table(name = "GR_OBJECT_NOTES")
public class GrObjectNotes extends Model {

    @Id
    @Column(updatable = false)
    public Long ID;

    @Column
    public Long OBJECT_REF_ID;

    @Column
    public Long COMMENTS_REF_ID;

    @Column
    public Date COMMENTS_DATE;

    @Column
    public String COMMENTS;

    @Column
    public Long LOGIN_ID;

    @Column
    public Long COMMENTS_TYPE;

    @Column
    public Long PARENT_ID;

    @Column
    public Double CS_ACTION_ID;

    @Column
    public Long USER_NO;

    //#IMPORT_SECTION#
}
