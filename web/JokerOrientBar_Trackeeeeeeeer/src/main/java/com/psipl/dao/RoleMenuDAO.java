package com.psipl.dao;

import com.psipl.model.RoleMenuModel;
import java.util.List;

public interface RoleMenuDAO {

    void save(RoleMenuModel roleMenu);

    List<RoleMenuModel> findAll();

    RoleMenuModel findById(Integer id);

    void deleteById(Integer id);

    List<RoleMenuModel> findParentMenus();

    void deleteByRoleId(Integer roleId);

    List<RoleMenuModel> findMenusByRoleId(Integer roleId);

    RoleMenuModel findByMenuName(String menuName);
}
