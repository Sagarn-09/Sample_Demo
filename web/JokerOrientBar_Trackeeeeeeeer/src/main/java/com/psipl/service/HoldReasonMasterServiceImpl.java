package com.psipl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.dao.HoldReasonMasterDAO;
import com.psipl.model.HoldReasonMasterModel;

@Service
@Transactional
public class HoldReasonMasterServiceImpl implements HoldReasonMasterService {

	@Autowired
	private HoldReasonMasterDAO holdReasonMasterDAO;

	@Override
	public List<HoldReasonMasterModel> getActiveHoldReasons() {
		return holdReasonMasterDAO.getActiveHoldReasons();
	}


	

}
