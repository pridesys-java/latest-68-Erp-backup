package com.pridesyserp.ap.jpa.entity;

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
@Table(name = "SA_JAVA_API_INTEGRATION")
public class JavaApiIntegration extends Model {

    @Id
    @Column(updatable = false)
    public Long INTEGRATION_NO;

    @Column
    public String MODULE_NAME;

    @Column
    public String MASTER_TABLE_NAME;

    @Column
    public String CHILD_TABLE_NAME;

    @Column
    public String FORM_NAME;

    @Column
    public String API;

    @Column
    public Long DATA_SAVE_TYPE;

    @Column
    public Long API_STATUS;

    @Column
    public String API_URL;

}
