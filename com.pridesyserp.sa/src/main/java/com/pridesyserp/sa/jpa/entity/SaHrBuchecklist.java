
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_BUCHECKLIST")
public class SaHrBuchecklist extends Model {

	@Id
	@Column(updatable = false)
	public Long BUCHECKLIST_NO;

	@Column
	public Long EXITCHECKLIST_NO;

	@Column
	public Long BU_NO;

	@Column
	public Long ORDER_SL;

}
