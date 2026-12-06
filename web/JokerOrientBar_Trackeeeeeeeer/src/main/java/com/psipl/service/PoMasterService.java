package com.psipl.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.psipl.model.ClientMasterModel;
import com.psipl.model.POMasterModel;

public interface PoMasterService {

	public void savePOMaster(POMasterModel po);

	public List<String> findPoNumbersByClientId(Long clientID);

	public void updatePoFilesByPoNo(String poNo, String apprDesignPath, String poTenderDocPath);

	public void terminatePoByNo(String poNo, String terminationReason);

	public BigDecimal getPoBalanceByPoNo(String poNo);

	public List<ClientMasterModel> getExtendableClientList();

	public void extendPO(Long clientID, String trim, Integer years, Date extDate);

	public List<String> findExtendablePoNumbersByClientId(Long clientID);

	public Date getPoEndDateByClientAndPoNo(Long clientID, String poNo);

	public List<String> findActivePoNumbersByClientId(Long clientID);
}
