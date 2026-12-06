package com.psipl.service;

import java.util.List;

import com.psipl.DTO.JobDetailDTO;
import com.psipl.DTO.JobProductionTrackingDTO;
import com.psipl.bean.JobDetailBean;
import com.psipl.bean.UserBean;
import com.psipl.model.DeleteJobDetailModel;
import com.psipl.model.JobDetailModel;
import com.psipl.model.ProcessDetailModel;

public interface JobDetailService {

	public void save(JobDetailModel jobDetail);

	public List<JobDetailModel> findAll();

	public Long findAllCounts(JobDetailBean bean);

	public List<JobDetailModel> findAllFilter(JobDetailBean bean);
	
	public List<JobDetailModel> findAllFilterExcel(JobDetailBean bean);
	
	public List<Object[]> findProcessStatusQuantities();
	
	public List<UserBean> findUsersByType(String userType);
	
	public List<UserBean> findInchargeUsers();

	public void saveJobDetailWithProcesses(JobDetailModel model, String[] selectedProcesses);

	public List<JobDetailDTO> findPendingRegularJobDetails(String filterType, String data);

	public Integer getNextJobId();

	public JobDetailModel findByJobId(Integer jobId);

	public List<String> findActiveProcessNamesByJobAutoId(Integer autoId);

	public void saveUpdate(String actionType, JobDetailModel existingModel, UserBean loggedInUser, String remark,
			String holdReasonValue);

	public boolean holdStatusByJobDetailAutoId(Integer jobDetailAutoId);

	public List<JobProductionTrackingDTO> findProductionTrackingDetailsByJobDetailAutoId(Integer jobDetailAutoId);

	public List<DeleteJobDetailModel> findHoldStatusHistoryByJobDetailAutoId(Integer jobDetailAutoId);
	
	//public void delete(Integer id);

}