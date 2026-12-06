package com.psipl.service;

import java.util.Date;
import java.util.List;

import com.psipl.model.OffsetMasterModel;

public interface OffsetMasterService {

	public List<String> findDistinctMachineNames();

	public List<OffsetMasterModel> findOffsetMasterList(String selectedMachine);

	public Date findLastJobScheduleDate(String selectedMachine);

	
}
