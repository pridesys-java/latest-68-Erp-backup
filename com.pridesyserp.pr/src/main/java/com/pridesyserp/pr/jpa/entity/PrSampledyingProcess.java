package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_SAMPLEDYING_PROCESS")
public class PrSampledyingProcess extends Model {

	@Id
	@Column(updatable = false)
    public Long SAMPLEDYING_PROCESS_NO;

    @Column
    public Long SAMPLEDYING_NO;

    @Column
    public Double SL_NO;

    @Column
    public Double PROCESS_NO;

}
