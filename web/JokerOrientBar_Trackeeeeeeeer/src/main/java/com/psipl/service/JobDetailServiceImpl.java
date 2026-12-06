package com.psipl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.DTO.JobDetailDTO;
import com.psipl.DTO.JobProductionTrackingDTO;
import com.psipl.bean.JobDetailBean;
import com.psipl.bean.UserBean;
import com.psipl.dao.JobDetailDAO;
import com.psipl.model.DeleteJobDetailModel;
import com.psipl.model.JobDetailModel;
import com.psipl.model.ProcessDetailModel;

@Service
@Transactional
public class JobDetailServiceImpl implements JobDetailService {

	@Autowired
	private JobDetailDAO jobDetailDAO;

	@Override
	public void save(JobDetailModel jobDetail) {
		jobDetailDAO.save(jobDetail);
	}

	@Override
	public List<JobDetailModel> findAll() {
		return jobDetailDAO.findAll();
	}

	@Override
	public Long findAllCounts(JobDetailBean bean) {
		return jobDetailDAO.findAllCounts(bean);
	}

	@Override
	public List<JobDetailModel> findAllFilter(JobDetailBean bean) {
		return jobDetailDAO.findAllFilter(bean);
	}
	
	@Override
	public List<JobDetailModel> findAllFilterExcel(JobDetailBean bean) {
		return jobDetailDAO.findAllFilterExcel(bean);
	}

	@Override
	public List<Object[]> findProcessStatusQuantities() {
		return jobDetailDAO.findProcessStatusQuantities();
	}

	@Override
	public List<UserBean> findUsersByType(String userType) {
		return jobDetailDAO.findUsersByType(userType);
	}

	@Override
	public List<UserBean> findInchargeUsers() {
		return jobDetailDAO.findInchargeUsers();
	}

	@Override
	public void saveJobDetailWithProcesses(JobDetailModel model, String[] selectedProcesses) {
		jobDetailDAO.saveJobDetailWithProcesses(model,selectedProcesses);
	}

	@Override
	public List<JobDetailDTO> findPendingRegularJobDetails(String filterType, String data) {
		return jobDetailDAO.findPendingRegularJobDetails(filterType,data);
	}

	@Override
	public Integer getNextJobId() {
		return jobDetailDAO.getNextJobId();
	}

	@Override
	public JobDetailModel findByJobId(Integer jobId) {
		return jobDetailDAO.findByJobId(jobId);
	}

	@Override
	public List<String> findActiveProcessNamesByJobAutoId(Integer autoId) {
		return jobDetailDAO.findActiveProcessNamesByJobAutoId(autoId);
	}

	@Override
	public void saveUpdate(String actionType, JobDetailModel existingModel, UserBean loggedInUser, String remark,
			String holdReasonValue) {
		jobDetailDAO.saveUpdate(actionType,existingModel,loggedInUser,remark,holdReasonValue);
	}

	@Override
	public boolean holdStatusByJobDetailAutoId(Integer jobDetailAutoId) {
		return jobDetailDAO.holdStatusByJobDetailAutoId(jobDetailAutoId);
	}

	@Override
	public List<JobProductionTrackingDTO> findProductionTrackingDetailsByJobDetailAutoId(Integer jobDetailAutoId) {
		return jobDetailDAO.findProductionTrackingDetailsByJobDetailAutoId(jobDetailAutoId);
	}

	@Override
	public List<DeleteJobDetailModel> findHoldStatusHistoryByJobDetailAutoId(Integer jobDetailAutoId) {
		return jobDetailDAO.findHoldStatusHistoryByJobDetailAutoId(jobDetailAutoId);
	}


//	@Override
//	public void delete(Integer id) {
//		jobDetailDAO.delete(id);
//	}

}