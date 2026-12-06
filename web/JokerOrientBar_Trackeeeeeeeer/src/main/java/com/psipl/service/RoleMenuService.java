package com.psipl.service;

import com.psipl.model.RoleMenuModel;
import java.util.List;

public interface RoleMenuService {



    void save(RoleMenuModel roleMenu);

    List<RoleMenuModel> findAll();

    RoleMenuModel findById(Integer id);

    void deleteById(Integer id);

    List<RoleMenuModel> findParentMenus();

    void deleteByRoleId(Integer roleId);

    List<RoleMenuModel> findMenusByRoleId(Integer roleId);

    RoleMenuModel findByMenuName(String menuName);
    
}
