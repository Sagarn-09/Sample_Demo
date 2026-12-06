package com.psipl.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.DTO.DepartmentwiseDTO;
import com.psipl.DTO.JobDetailDTO;
import com.psipl.dao.DepartmentwiseDAO;

@Service
@Transactional
public class DepartmentwiseServiceImpl implements DepartmentwiseService {

	@Autowired
	private DepartmentwiseDAO departmentwiseDAO;

	@Override
	public List<String> findDistinctProcessNames() {
		return departmentwiseDAO.findDistinctProcessNames();
	}

	@Override
	public List<DepartmentwiseDTO> findDepartmentwiseList(String processName) {
		return departmentwiseDAO.findDepartmentwiseList(processName);
	}
	

	@Override
	public List<JobDetailDTO> findJobDetailsCustomList(String filterType, String data) {
		return departmentwiseDAO.findJobDetailsCustomList(filterType,data);
	}

	@Override
	public Map<Integer, Date> getJobPlanDateMap(String jobDetailAutoIds) {
		return departmentwiseDAO.getJobPlanDateMap(jobDetailAutoIds);
	}

	@Override
	public List<String> findProcessNamesUserwise(String viewProcess) {
		return departmentwiseDAO.findProcessNamesUserwise(viewProcess);
	}

}