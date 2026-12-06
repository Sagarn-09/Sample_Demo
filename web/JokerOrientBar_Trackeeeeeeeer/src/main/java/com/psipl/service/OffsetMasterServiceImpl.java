package com.psipl.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.dao.OffsetMasterDAO;
import com.psipl.model.OffsetMasterModel;

@Service
@Transactional
public class OffsetMasterServiceImpl implements OffsetMasterService {

	@Autowired
	private OffsetMasterDAO offsetMasterDAO;

	@Override
	public List<String> findDistinctMachineNames() {
		return offsetMasterDAO.findDistinctMachineNames();
	}

	@Override
	public List<OffsetMasterModel> findOffsetMasterList(String selectedMachine) {
		return offsetMasterDAO.findOffsetMasterList(selectedMachine);
	}

	@Override
	public Date findLastJobScheduleDate(String selectedMachine) {
		return offsetMasterDAO.findLastJobScheduleDate(selectedMachine);
	}

}
