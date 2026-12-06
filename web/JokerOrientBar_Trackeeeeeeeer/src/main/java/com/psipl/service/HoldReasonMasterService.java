package com.psipl.service;

import java.util.List;

import com.psipl.model.HoldReasonMasterModel;

public interface HoldReasonMasterService {

	public List<HoldReasonMasterModel> getActiveHoldReasons();

}
