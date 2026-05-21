package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_ITEM_GROUP_USER")
public class SlInItemGroupUser extends Model {

	@Id
	@Column(updatable = false)
	public Long GROUP_USER_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long BU_NO;

	@Column
	public Date EVENT_DT;

	@Column
	public Long ITEM_NO;

}
