package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ARTWORKTYPE")
public class GrArtworktype extends Model {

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
    public List<GrArtworkuser> GR_ARTWORKUSER;

    @Transient
    public List<GrArtworktypebu> GR_ARTWORKTYPEBU;

    @Transient
    public List<GrArtworksubtype> GR_ARTWORKSUBTYPE;

    //#IMPORT_SECTION#
}
