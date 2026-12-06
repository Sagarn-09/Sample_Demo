package com.psipl.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.dao.PoMasterDAO;
import com.psipl.model.ClientMasterModel;
import com.psipl.model.POMasterModel;

@Service
@Transactional
public class PoMasterServiceImpl implements PoMasterService {

	@Autowired
	private PoMasterDAO poMasterDAO;

	@Override
	public void savePOMaster(POMasterModel po) {
		poMasterDAO.savePOMaster(po);
	}

	@Override
	public List<String> findPoNumbersByClientId(Long clientID) {
		return poMasterDAO.findPoNumbersByClientId(clientID);
	}

	@Override
	public void updatePoFilesByPoNo(String poNo, String apprDesignPath, String poTenderDocPath) {
		 poMasterDAO.updatePoFilesByPoNo(poNo,apprDesignPath,poTenderDocPath);
		
	}

	@Override
	public void terminatePoByNo(String poNo, String terminationReason) {
		 poMasterDAO.terminatePoByNo(poNo,terminationReason);
	}

	@Override
	public BigDecimal getPoBalanceByPoNo(String poNo) {
		return poMasterDAO.getPoBalanceByPoNo(poNo);
	}

	@Override
	public List<ClientMasterModel> getExtendableClientList() {
		return poMasterDAO.getExtendableClientList();
	}

	@Override
	public void extendPO(Long clientID, String trim, Integer years, Date extDate) {
		poMasterDAO.extendPO(clientID,trim,years,extDate);
	}

	@Override
	public List<String> findExtendablePoNumbersByClientId(Long clientID) {
		return poMasterDAO.findExtendablePoNumbersByClientId(clientID);
	}

	@Override
	public Date getPoEndDateByClientAndPoNo(Long clientID, String poNo) {
		return poMasterDAO.getPoEndDateByClientAndPoNo(clientID,poNo);
	}

	@Override
	public List<String> findActivePoNumbersByClientId(Long clientID) {
		return poMasterDAO.findActivePoNumbersByClientId(clientID);
	}
}