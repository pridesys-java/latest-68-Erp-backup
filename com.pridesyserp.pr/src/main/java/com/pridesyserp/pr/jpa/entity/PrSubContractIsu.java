package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_SUB_CONTRACT_ISU")
public class PrSubContractIsu extends Model {

	@Id
	@Column(updatable = false)
	public Long SUBISU_NO;

	@Column
	public String SUBISU_ID;

	@Column
	public Long ISU_TYPE;

	@Column
	public Date ISU_DATE;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public String CHALLAN_NO;

	@Column
	public Date CHALLAN_DATE;

	@Column
	public String DESCR;

	@Column
	public Long ONLY_FINISH;

	@Column
	public Long CONTRACT_NO;

	@Column
	public String ORDER_TYPE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String REF_CHALLAN_NO;

	@Column
	public Date REF_CHALLAN_DATE;

	@Column
	public String CONTRACT_ID;

	@Column
	public Date CON_DATE;

	@Column
	public Long RETURN_FLAG;

	@Column
	public String AUTO_CHALAN_NO;

	@Column
	public String VEHICLE_NO;

	@Column
	public String DRIVER_NAME;

	@Column
	public String DRIVER_TEL;

	@Column
	public String PLACE_OF_DESTINATION;

	@Column
	public String DESTINATION_CONTRACT;

	@Column
	public String REF_NO;

	@Column
	public Long DUMMY_ISU_TYPE;

	@Column
	public Long ITEM_NO;

	@Transient
	public List<PrSubContractdtlIsu> PR_SUB_CONTRACTDTL_ISU;
}
