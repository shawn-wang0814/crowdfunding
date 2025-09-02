package com.atguigu.crowd.service.api;

import java.util.List;

import com.atguigu.crowd.entity.Admin;
import com.github.pagehelper.PageInfo;

public interface AdminService {
	
	void saveAdmin(Admin admin);

	List<Admin> getAll();
	
	Admin getAdminByLoginAcct(String loginAcct, String userPwd);
	Admin getAdminById(Integer id);
	PageInfo<Admin> getPageInfo(String keyword,Integer pageNum,Integer pageSize);
	void addAdmin(Admin admin);
	void updateAdmin(Admin admin);
	void deleteAdminById(Integer id);
}
