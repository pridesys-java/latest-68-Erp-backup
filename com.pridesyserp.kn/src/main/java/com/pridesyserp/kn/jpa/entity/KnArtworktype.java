package com.pridesyserp.kn.jpa.entity;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.kn.jpa.entity.KnArtworksubtype;
import com.pridesyserp.kn.jpa.entity.KnArtworktypebu;
import com.pridesyserp.kn.jpa.entity.KnArtworkuser;

@Entity
@Table(name = "KN_ARTWORKTYPE")
public class KnArtworktype extends Model {

    @Id
    @Column(updatable = false)
    public Long ARTWORKTYPE_NO;

    @Column
    public String ARTWORKTYPE_ID;

    @Column
    public String ARTWORKTYPE_NAME;

    @Column
    public Long DEF_SUPPLIER_NO;

    @Column
    public Long RETURN_TYPE;

    @Column
    public Long IF_SIZE_REQUIRED;

    @Column
    public Long IF_SUBTYPE_REQUIRED;

    @Column
    public Long PROCESS_NO;

    @Column
    public Long IF_FLOOR_REQUIRED;

    @Column
    public Long IF_SIZE_WISE_VALID_FLAG;

    @Column
    public Long PROCESS_TYPE;

    @Column
    public Long PRODUCTION_VALIDATION_TYPE;

    @Column
    public Long FLOOR_VALIDATION_FLAG;

    @Transient
    public List<KnArtworkuser> KN_ARTWORKUSER;

    @Transient
    public List<KnArtworktypebu> KN_ARTWORKTYPEBU;

    @Transient
    public List<KnArtworksubtype> KN_ARTWORKSUBTYPE;

    //#IMPORT_SECTION#
}
