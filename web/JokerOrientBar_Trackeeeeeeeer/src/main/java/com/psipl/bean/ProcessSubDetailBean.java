package com.psipl.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.psipl.model.ProcessSubDetailModel;

public class ProcessSubDetailBean implements Serializable {
	private static final long serialVersionUID = -723583058586873479L;

	 private Integer processSubDetailAutoId = null;
	    private Integer processDetailAutoId = null;
	    private Integer jobDetailAutoId = null;
	    private Integer processMasterAutoId = null;
	    private Integer jobQuantity = null;
	    private String processName = null;
	    private Integer doneQuantity = null;
	    private Integer balanceQuantity = null;
	    private Date doneDatetime = null;
	    private Integer jobDoneUserId = null;
	    private String delayReason = null;
	    private Date addDateTime = null;
	    private String subProcessName = null;
	    private String remark = null;
	    private String machineName = null;
	    private Integer planningSubDetailAutoId = null;
	    private Boolean processIsDeleted = null;
	    private Integer wastage = null;
		public Integer getProcessSubDetailAutoId() {
			return processSubDetailAutoId;
		}
		public void setProcessSubDetailAutoId(Integer processSubDetailAutoId) {
			this.processSubDetailAutoId = processSubDetailAutoId;
		}
		public Integer getProcessDetailAutoId() {
			return processDetailAutoId;
		}
		public void setProcessDetailAutoId(Integer processDetailAutoId) {
			this.processDetailAutoId = processDetailAutoId;
		}
		public Integer getJobDetailAutoId() {
			return jobDetailAutoId;
		}
		public void setJobDetailAutoId(Integer jobDetailAutoId) {
			this.jobDetailAutoId = jobDetailAutoId;
		}
		public Integer getProcessMasterAutoId() {
			return processMasterAutoId;
		}
		public void setProcessMasterAutoId(Integer processMasterAutoId) {
			this.processMasterAutoId = processMasterAutoId;
		}
		public Integer getJobQuantity() {
			return jobQuantity;
		}
		public void setJobQuantity(Integer jobQuantity) {
			this.jobQuantity = jobQuantity;
		}
		public String getProcessName() {
			return processName;
		}
		public void setProcessName(String processName) {
			this.processName = processName;
		}
		public Integer getDoneQuantity() {
			return doneQuantity;
		}
		public void setDoneQuantity(Integer doneQuantity) {
			this.doneQuantity = doneQuantity;
		}
		public Integer getBalanceQuantity() {
			return balanceQuantity;
		}
		public void setBalanceQuantity(Integer balanceQuantity) {
			this.balanceQuantity = balanceQuantity;
		}
		
		public Date getDoneDatetime() {
			return doneDatetime;
		}
		public void setDoneDatetime(Date doneDatetime) {
			this.doneDatetime = doneDatetime;
		}
		public Integer getJobDoneUserId() {
			return jobDoneUserId;
		}
		public void setJobDoneUserId(Integer jobDoneUserId) {
			this.jobDoneUserId = jobDoneUserId;
		}
		public String getDelayReason() {
			return delayReason;
		}
		public void setDelayReason(String delayReason) {
			this.delayReason = delayReason;
		}
		public Date getAddDateTime() {
			return addDateTime;
		}
		public void setAddDateTime(Date addDateTime) {
			this.addDateTime = addDateTime;
		}
		public String getSubProcessName() {
			return subProcessName;
		}
		public void setSubProcessName(String subProcessName) {
			this.subProcessName = subProcessName;
		}
		public String getRemark() {
			return remark;
		}
		public void setRemark(String remark) {
			this.remark = remark;
		}
		public String getMachineName() {
			return machineName;
		}
		public void setMachineName(String machineName) {
			this.machineName = machineName;
		}
		public Integer getPlanningSubDetailAutoId() {
			return planningSubDetailAutoId;
		}
		public void setPlanningSubDetailAutoId(Integer planningSubDetailAutoId) {
			this.planningSubDetailAutoId = planningSubDetailAutoId;
		}
		public Boolean getProcessIsDeleted() {
			return processIsDeleted;
		}
		public void setProcessIsDeleted(Boolean processIsDeleted) {
			this.processIsDeleted = processIsDeleted;
		}
		public Integer getWastage() {
			return wastage;
		}
		public void setWastage(Integer wastage) {
			this.wastage = wastage;
		}
	    
		public static ProcessSubDetailModel prepareModel(ProcessSubDetailBean bean) {
	        if (bean == null) {
	            return null;
	        }

	        ProcessSubDetailModel model = new ProcessSubDetailModel();

	        model.setProcessSubDetailAutoId(bean.getProcessSubDetailAutoId());
	        model.setProcessDetailAutoId(bean.getProcessDetailAutoId());
	        model.setJobDetailAutoId(bean.getJobDetailAutoId());
	        model.setProcessMasterAutoId(bean.getProcessMasterAutoId());
	        model.setJobQuantity(bean.getJobQuantity());
	        model.setProcessName(bean.getProcessName());
	        model.setDoneQuantity(bean.getDoneQuantity());
	        model.setBalanceQuantity(bean.getBalanceQuantity());
	        model.setDoneDatetime(bean.getDoneDatetime());
	        model.setJobDoneUserId(bean.getJobDoneUserId());
	        model.setDelayReason(bean.getDelayReason());
	        model.setAddDateTime(bean.getAddDateTime());
	        model.setSubProcessName(bean.getSubProcessName());
	        model.setRemark(bean.getRemark());
	        model.setMachineName(bean.getMachineName());
	        model.setPlanningSubDetailAutoId(bean.getPlanningSubDetailAutoId());
	        model.setProcessIsDeleted(bean.getProcessIsDeleted());
	        model.setWastage(bean.getWastage());

	        return model;
	    }

	    public static ProcessSubDetailBean prepareBean(ProcessSubDetailModel model) {
	        if (model == null) {
	            return null;
	        }

	        ProcessSubDetailBean bean = new ProcessSubDetailBean();

	        bean.setProcessSubDetailAutoId(model.getProcessSubDetailAutoId());
	        bean.setProcessDetailAutoId(model.getProcessDetailAutoId());
	        bean.setJobDetailAutoId(model.getJobDetailAutoId());
	        bean.setProcessMasterAutoId(model.getProcessMasterAutoId());
	        bean.setJobQuantity(model.getJobQuantity());
	        bean.setProcessName(model.getProcessName());
	        bean.setDoneQuantity(model.getDoneQuantity());
	        bean.setBalanceQuantity(model.getBalanceQuantity());
	        bean.setDoneDatetime(model.getDoneDatetime());
	        bean.setJobDoneUserId(model.getJobDoneUserId());
	        bean.setDelayReason(model.getDelayReason());
	        bean.setAddDateTime(model.getAddDateTime());
	        bean.setSubProcessName(model.getSubProcessName());
	        bean.setRemark(model.getRemark());
	        bean.setMachineName(model.getMachineName());
	        bean.setPlanningSubDetailAutoId(model.getPlanningSubDetailAutoId());
	        bean.setProcessIsDeleted(model.getProcessIsDeleted());
	        bean.setWastage(model.getWastage());

	        return bean;
	    }

	    public static List<ProcessSubDetailBean> prepareListBean(
	            List<ProcessSubDetailModel> listModel) {

	        List<ProcessSubDetailBean> beans = null;

	        if (listModel != null && !listModel.isEmpty()) {
	            beans = new ArrayList<ProcessSubDetailBean>();

	            for (ProcessSubDetailModel model : listModel) {
	                beans.add(prepareBean(model));
	            }
	        }

	        return beans;
	    }

	    public static List<ProcessSubDetailModel> prepareListModel(
	            List<ProcessSubDetailBean> beans) {

	        List<ProcessSubDetailModel> listModel = null;

	        if (beans != null && !beans.isEmpty()) {
	            listModel = new ArrayList<ProcessSubDetailModel>();

	            for (ProcessSubDetailBean bean : beans) {
	                listModel.add(prepareModel(bean));
	            }
	        }

	        return listModel;
	    }
}
