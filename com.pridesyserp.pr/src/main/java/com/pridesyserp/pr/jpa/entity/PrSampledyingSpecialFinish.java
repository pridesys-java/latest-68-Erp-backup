package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_SAMPLEDYING_SPECIAL_FINISH")
public class PrSampledyingSpecialFinish extends Model {

	@Id
	@Column(updatable = false)
    public Long SAMPLEDYING_SPECIAL_FINISH_NO;

    @Column
    public String SPECIAL_FINISH_NAME;

    @Column
    public Long SAMPLEDYING_NO;



}
