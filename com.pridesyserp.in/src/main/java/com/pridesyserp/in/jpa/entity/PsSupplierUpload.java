package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Asif Ahmed on 03-Nov-2022
 */
@Entity
@Table(name = "IN_SUPPLIER_UPLOAD")
public class PsSupplierUpload extends Model {

    @Id
    @Column
    public Long SUPPLIER_UPLOAD_NO;

    @Column
    public Long UPLOAD_NO;

    @Column
    public String SUPPLIER_ID;

    @Column
    public String SUPPLIER_NAME;

    @Column
    public String SHORT_NAME;

    @Column
    public Long OPENTING_BAL;

    @Column
    public String OPENING_DATE;

    @Column
    public String COMPANY_NAME;

    @Column
    public String DESCRIPTION;

    @Column
    public String ADDR1;

    @Column
    public String ADDR2;

    @Column
    public String PHONE1;

    @Column
    public String PHONE2;

    @Column
    public String MOBILE;

    @Column
    public String FAX;

    @Column
    public String EMAIL;

    @Column
    public String WEB;

    @Column
    public String CONTACT_P;

    @Column
    public String CONTACT_JOB;

    @Column
    public String CONTACT_PH;

    @Column
    public Long TYPE_NO;

}
