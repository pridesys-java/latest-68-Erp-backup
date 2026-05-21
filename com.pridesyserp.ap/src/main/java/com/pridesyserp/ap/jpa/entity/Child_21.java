package com.pridesyserp.ap.jpa.entity;



import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

/**
 *
 * @author rajuan
 */
@Entity
public class Child_21 extends Model {

    @Id
    @Column(updatable = false)
    public Long Master_NO;

    @Column
    public String Master_NAME;

}
