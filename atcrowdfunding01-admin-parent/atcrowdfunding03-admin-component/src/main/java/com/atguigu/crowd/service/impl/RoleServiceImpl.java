package com.atguigu.crowd.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.atguigu.crowd.entity.Role;
import com.atguigu.crowd.mapper.RoleMapper;
import com.atguigu.crowd.service.api.RoleService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

@Service
public class RoleServiceImpl implements RoleService {
	
	@Autowired
	RoleMapper roleMapper;

	@Override
	public PageInfo<Role> getPageInfo(Integer pageNum, Integer pageSize, String keyword) {
		// TODO Auto-generated method stub
		PageHelper.startPage(pageNum, pageSize);
		List<Role> roleList = roleMapper.selectRoleByKeyword(keyword);
		return new PageInfo<Role>(roleList);
	}

	@Override
	public void createRole(String roleName) {
		Role role = new Role();
		role.setName(roleName);
		// TODO Auto-generated method stub
		roleMapper.insert(role);
		
	}

	@Override
	public void deleteRoles(List<String> idList) {
		// TODO Auto-generated method stub
		for(String id:idList) {
			roleMapper.deleteByPrimaryKey(Integer.parseInt(id));
		}
	}

	@Override
	public Integer updateRole(Role role) {
		int updateCount = roleMapper.updateByPrimaryKeySelective(role);
		return updateCount;
	}

	@Override
	public void deleteRole(Integer id) {
		// TODO Auto-generated method stub
		roleMapper.deleteByPrimaryKey(id);
	}

	

}
