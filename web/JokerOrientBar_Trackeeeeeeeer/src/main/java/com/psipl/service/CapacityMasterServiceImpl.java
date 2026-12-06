package com.psipl.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.dao.CapacityMasterDAO;
import com.psipl.model.CapacityMasterModel;

@Service
@Transactional
public class CapacityMasterServiceImpl implements CapacityMasterService {

	@Autowired
	private CapacityMasterDAO capacityMasterDAO;

	@Override
	public List<String> findDistinctProcessNames() {
		return capacityMasterDAO.findDistinctProcessNames();
	}

	@Override
	public List<CapacityMasterModel> findCapacityMasterList(String selectedProcess) {
		return capacityMasterDAO.findCapacityMasterList(selectedProcess);
	}

	@Override
	public Date findLastJobScheduleDate(String selectedProcess) {
		return capacityMasterDAO.findLastJobScheduleDate(selectedProcess);
	}

	@Override
	public CapacityMasterModel findById(BigDecimal id) {
		return capacityMasterDAO.findById(id);
	}

	@Override
	public void saveOrUpdate(CapacityMasterModel model) {
		capacityMasterDAO.saveOrUpdate(model);
	}

	@Override
	public List<CapacityMasterModel> findFusingLaminationList() {
		return capacityMasterDAO.findFusingLaminationList();
	}

	@Override
	public Date findLastFusingLaminationScheduleDate() {
		return capacityMasterDAO.findLastFusingLaminationScheduleDate();
	}

	@Override
	public List<CapacityMasterModel> findPvcCardCuttingList() {
		return capacityMasterDAO.findPvcCardCuttingList();
	}

	@Override
	public Date findLastPvcCardCuttingScheduleDate() {
		return capacityMasterDAO.findLastPvcCardCuttingScheduleDate();
	}

}
