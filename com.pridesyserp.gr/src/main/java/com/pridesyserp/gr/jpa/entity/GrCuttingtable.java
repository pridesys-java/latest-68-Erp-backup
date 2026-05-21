package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_CUTTINGTABLE")
public class GrCuttingtable extends Model {

	@Id
	@Column(updatable = false)
	public Long CUTTINGTABLE_NO;

	@Column
	public String CUTTINGTABLE_NAME;

	@Column
	public Long FLOOR_NO;

	@Transient
	public List<GrLayermanlist> GR_LAYERMANLIST;
}
