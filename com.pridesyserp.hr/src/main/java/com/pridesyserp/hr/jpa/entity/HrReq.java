package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicUpdate;

@Entity
@Table(name = "HR_REQ")
@DynamicUpdate(value = true)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HrReq extends Model {

    @Id
    @Column(updatable = false)
    public Long REQ_NO;

    @TableId
    @Column(updatable = false)
    public String REQ_ID;

    @Column
    public Long REASON_NO;

    @Column
    public String MEMO_NO;

    @Column
    public Date REQ_DATE;

    @Column
    public Long REQ_BY;

    @Column
    public Long REQ_BU_NO;

    @Column
    public Long CHECKED_BY;

    @Column
    public Long LETTER_NO;

    @Column
    public String STATUS;

    @Column
    public String HEADER;

    @Column
    public String BODY;

    @Column
    public String FOOTER;

    @Transient
    public List<HrReqdtl> DTL_LIST;

    @Transient
    public String BU_NAME;

    @Transient
    public String REQ_BY_NAME;

    @Transient
    public String STATUS_BY_NAME;

    @Transient
    public String REASON;

    @Transient
    public String DESCR;

    @Transient
    public Long STATUS_NO;

    @Transient
    public String REMARKS;

    @Transient
    public String SUBMENU_ID;
    
     @Transient
    public Long BU_NO;

}
