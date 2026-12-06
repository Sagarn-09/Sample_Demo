package com.psipl.dao;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.psipl.model.CapacityMasterModel;

public interface CapacityMasterDAO {

	public List<String> findDistinctProcessNames();

	public List<CapacityMasterModel> findCapacityMasterList(String processName);

	public Date findLastJobScheduleDate(String processName);

	public CapacityMasterModel findById(BigDecimal id);

	public void saveOrUpdate(CapacityMasterModel model);

	public List<CapacityMasterModel> findFusingLaminationList();

	public Date findLastFusingLaminationScheduleDate();

	public List<CapacityMasterModel> findPvcCardCuttingList();

	public Date findLastPvcCardCuttingScheduleDate();
	
}
