package com.psipl.dao;

import java.util.List;

import com.psipl.model.HoldReasonMasterModel;

public interface HoldReasonMasterDAO {

	public List<HoldReasonMasterModel> getActiveHoldReasons();
}
