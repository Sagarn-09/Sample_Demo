package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.psipl.model.JobSubCategoryMasterModel;

public class JobSubCategoryMasterBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;

	private Integer jobSubCategoryAutoId = null;
	private String jobName = null;
	private Integer jobCategoryAutoId = null;
	private String jobType = null;

	public Integer getJobSubCategoryAutoId() {
		return jobSubCategoryAutoId;
	}

	public void setJobSubCategoryAutoId(Integer jobSubCategoryAutoId) {
		this.jobSubCategoryAutoId = jobSubCategoryAutoId;
	}

	public String getJobName() {
		return jobName;
	}

	public void setJobName(String jobName) {
		this.jobName = jobName;
	}

	public Integer getJobCategoryAutoId() {
		return jobCategoryAutoId;
	}

	public void setJobCategoryAutoId(Integer jobCategoryAutoId) {
		this.jobCategoryAutoId = jobCategoryAutoId;
	}

	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}

	public static JobSubCategoryMasterModel prepareModel(JobSubCategoryMasterBean bean) {

		if (bean == null || bean.getJobSubCategoryAutoId() == null
				|| bean.getJobSubCategoryAutoId() <= 0) {
			return null;
		}

		JobSubCategoryMasterModel model = new JobSubCategoryMasterModel();

		model.setJobSubCategoryAutoId(bean.getJobSubCategoryAutoId());
		model.setJobName(bean.getJobName());
		model.setJobCategoryAutoId(bean.getJobCategoryAutoId());
		model.setJobType(bean.getJobType());

		return model;
	}

	public static JobSubCategoryMasterBean prepareBean(JobSubCategoryMasterModel model) {

		if (model == null) {
			return null;
		}

		JobSubCategoryMasterBean bean = new JobSubCategoryMasterBean();

		bean.setJobSubCategoryAutoId(model.getJobSubCategoryAutoId());
		bean.setJobName(model.getJobName());
		bean.setJobCategoryAutoId(model.getJobCategoryAutoId());
		bean.setJobType(model.getJobType());

		return bean;
	}

	public static List<JobSubCategoryMasterBean> prepareListBean(List<JobSubCategoryMasterModel> listModel) {

		List<JobSubCategoryMasterBean> beans = null;

		if (listModel != null && !listModel.isEmpty()) {
			beans = new ArrayList<>();

			for (JobSubCategoryMasterModel model : listModel) {
				JobSubCategoryMasterBean prepared = prepareBean(model);
				if (prepared != null) {
					beans.add(prepared);
				}
			}
		}

		return beans;
	}

	public static List<JobSubCategoryMasterModel> prepareListModel(List<JobSubCategoryMasterBean> beans) {

		List<JobSubCategoryMasterModel> listModel = null;

		if (beans != null && !beans.isEmpty()) {
			listModel = new ArrayList<>();

			for (JobSubCategoryMasterBean bean : beans) {
				JobSubCategoryMasterModel prepared = prepareModel(bean);
				if (prepared != null) {
					listModel.add(prepared);
				}
			}
		}

		return listModel;
	}
}
