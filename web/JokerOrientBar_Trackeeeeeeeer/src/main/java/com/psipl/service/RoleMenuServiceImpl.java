package com.psipl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psipl.dao.RoleMenuDAO;
import com.psipl.model.RoleMenuModel;

@Service
@Transactional
public class RoleMenuServiceImpl implements RoleMenuService {

    @Autowired
    private RoleMenuDAO roleMenuDAO;

    @Override
    public void save(RoleMenuModel roleMenu) {
        roleMenuDAO.save(roleMenu);
    }

    @Override
    public List<RoleMenuModel> findAll() {
        return roleMenuDAO.findAll();
    }

    @Override
    public RoleMenuModel findById(Integer id) {
        return roleMenuDAO.findById(id);
    }

    @Override
    public void deleteById(Integer id) {
        roleMenuDAO.deleteById(id);
    }

    @Override
    public List<RoleMenuModel> findParentMenus() {
        return roleMenuDAO.findParentMenus();
    }

    @Override
    public void deleteByRoleId(Integer roleId) {
        roleMenuDAO.deleteByRoleId(roleId);
    }

    @Override
    public List<RoleMenuModel> findMenusByRoleId(Integer roleId) {
        return roleMenuDAO.findMenusByRoleId(roleId);
    }

    @Override
    public RoleMenuModel findByMenuName(String menuName) {
        return roleMenuDAO.findByMenuName(menuName);
    }
}
