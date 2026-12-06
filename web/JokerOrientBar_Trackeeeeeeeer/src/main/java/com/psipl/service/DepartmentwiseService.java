package com.psipl.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.psipl.DTO.DepartmentwiseDTO;
import com.psipl.DTO.JobDetailDTO;

public interface DepartmentwiseService {

	public List<DepartmentwiseDTO> findDepartmentwiseList(String processName);
	
	public List<String> findDistinctProcessNames();
	
	public List<JobDetailDTO> findJobDetailsCustomList(String filterType, String data);

	public Map<Integer, Date> getJobPlanDateMap(String jobDetailAutoIds);
	
	public List<String> findProcessNamesUserwise(String viewProcess);

}