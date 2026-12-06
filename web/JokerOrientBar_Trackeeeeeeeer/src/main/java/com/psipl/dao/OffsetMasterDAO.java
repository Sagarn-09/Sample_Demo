package com.psipl.dao;

import java.util.Date;
import java.util.List;

import com.psipl.model.OffsetMasterModel;

public interface OffsetMasterDAO {

	public List<String> findDistinctMachineNames();

	public List<OffsetMasterModel> findOffsetMasterList(String selectedMachine);

	public Date findLastJobScheduleDate(String selectedMachine);

	
}
