package com.psipl.service;

import java.util.List;

import com.psipl.model.ClientMasterModel;

public interface ClientService {
	
	public void save(ClientMasterModel clientModel);

	public List<ClientMasterModel> getClientList();
	
	public List<ClientMasterModel> getClientsWithPendingPo();

	public List<ClientMasterModel> getClientsWithActivePOs();

}
