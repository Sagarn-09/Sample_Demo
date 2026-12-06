package com.psipl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.dao.SecurityFeaturesDAO;

@Service
@Transactional
public class SecurityFeaturesServiceImpl implements SecurityFeaturesService {

	@Autowired
	private SecurityFeaturesDAO securityFeaturesDAO;

	@Override
	public List<String> getSecurityFeaturesList() {
		return securityFeaturesDAO.getSecurityFeaturesList();

	}

}
