package com.atguigu.crowd.service.api;

import java.util.List;

import com.atguigu.crowd.entity.Role;
import com.github.pagehelper.PageInfo;

public interface RoleService {
	PageInfo<Role> getPageInfo(Integer pageNum,Integer pageSize,String keyword);
	void createRole(String roleName);
	void deleteRoles(List<String> idList);
	Integer updateRole(Role role);
	void deleteRole(Integer id);
}
