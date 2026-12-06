package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.psipl.model.JobCategoryMasterModel;

public class JobCategoryMasterBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;
	
	

	@Override
	public String toString() {
		return "JobCategoryMasterBean [jobCategoryMasterAutoId=" + jobCategoryMasterAutoId + ", jobCategoryName="
				+ jobCategoryName + "]";
	}

	private Integer jobCategoryMasterAutoId = null;
	private String jobCategoryName = null;

	public Integer getJobCategoryMasterAutoId() {
		return jobCategoryMasterAutoId;
	}

	public void setJobCategoryMasterAutoId(Integer jobCategoryMasterAutoId) {
		this.jobCategoryMasterAutoId = jobCategoryMasterAutoId;
	}

	public String getJobCategoryName() {
		return jobCategoryName;
	}

	public void setJobCategoryName(String jobCategoryName) {
		this.jobCategoryName = jobCategoryName;
	}

	public static JobCategoryMasterModel prepareModel(JobCategoryMasterBean bean) {

		if (bean == null || bean.getJobCategoryMasterAutoId() == null
				|| bean.getJobCategoryMasterAutoId() <= 0) {
			return null;
		}

		JobCategoryMasterModel model = new JobCategoryMasterModel();

		model.setJobCategoryMasterAutoId(bean.getJobCategoryMasterAutoId());
		model.setJobCategoryName(bean.getJobCategoryName());

		return model;
	}

	public static JobCategoryMasterBean prepareBean(JobCategoryMasterModel model) {

		if (model == null) {
			return null;
		}

		JobCategoryMasterBean bean = new JobCategoryMasterBean();

		bean.setJobCategoryMasterAutoId(model.getJobCategoryMasterAutoId());
		bean.setJobCategoryName(model.getJobCategoryName());

		return bean;
	}

	public static List<JobCategoryMasterBean> prepareListBean(List<JobCategoryMasterModel> listModel) {

		List<JobCategoryMasterBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList<>();

			for (JobCategoryMasterModel model : listModel) {
				beans.add(prepareBean(model));
			}
		}

		return beans;
	}

	public static List<JobCategoryMasterModel> prepareListModel(List<JobCategoryMasterBean> beans) {

		List<JobCategoryMasterModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList<>();

			for (JobCategoryMasterBean bean : beans) {
				JobCategoryMasterModel prepared = prepareModel(bean);
				if (prepared != null) {
					listModel.add(prepared);
				}
			}
		}

		return listModel;
	}
}
