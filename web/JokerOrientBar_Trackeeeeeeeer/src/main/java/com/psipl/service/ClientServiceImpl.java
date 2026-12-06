package com.psipl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.dao.ClientDAO;
import com.psipl.model.ClientMasterModel;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {

	@Autowired
	private ClientDAO clientDAO;

	@Override
	public void save(ClientMasterModel clientModel) {
		clientDAO.save(clientModel);
	}

	@Override
	public List<ClientMasterModel> getClientList() {
		return clientDAO.getClientList();
	}

	@Override
	public List<ClientMasterModel> getClientsWithPendingPo() {
		return clientDAO.getClientsWithPendingPo();
	}

	@Override
	public List<ClientMasterModel> getClientsWithActivePOs() {
		return clientDAO.getClientsWithActivePOs();
	}

}
