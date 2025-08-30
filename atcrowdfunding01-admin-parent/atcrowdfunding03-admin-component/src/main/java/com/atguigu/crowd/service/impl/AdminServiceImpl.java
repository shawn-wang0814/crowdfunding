package com.atguigu.crowd.service.impl;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.atguigu.crowd.constant.CrowdContsant;
import com.atguigu.crowd.entity.Admin;
import com.atguigu.crowd.entity.AdminExample;
import com.atguigu.crowd.entity.AdminExample.Criteria;
import com.atguigu.crowd.exception.LoginFailedException;
import com.atguigu.crowd.mapper.AdminMapper;
import com.atguigu.crowd.service.api.AdminService;
import com.atguigu.crowd.util.CrowdUtil;

@Service
public class AdminServiceImpl implements AdminService {
	
	@Autowired
	private AdminMapper adminMapper;

	@Override
	public void saveAdmin(Admin admin) {
		
		adminMapper.insert(admin);
		
		// throw new RuntimeException();
		
	}

	@Override
	public List<Admin> getAll() {
		return adminMapper.selectByExample(new AdminExample());
	}

	@Override
	public Admin getAdminByLoginAcct(String loginAcct, String userPwd) {
		// TODO Auto-generated method stub
		AdminExample adminExample = new AdminExample();
		Criteria criteria = adminExample.createCriteria();
		criteria.andLoginAcctEqualTo(loginAcct);
		List<Admin> adminList = adminMapper.selectByExample(adminExample);
		if(adminList == null || adminList.size() == 0) {
			throw new LoginFailedException(CrowdContsant.MESSAGE_STRING_INVALIDATE_STRING);
		}
		if(adminList.size() > 1) {
			throw new LoginFailedException(CrowdContsant.MESSAGE_SYSTEM_ERROR_LOGIN_NOT_UNIQUE);
		}
		Admin admin = adminList.get(0);
		if (admin == null) {
			throw new LoginFailedException(CrowdContsant.MESSAGE_LOGIN_FAILED);
			
		}
		String userPswdDB = admin.getUserPswd();
		String userPswdForm = CrowdUtil.md5(userPwd);
		if(!Objects.equals(userPswdDB, userPswdForm)) {
			throw new LoginFailedException(CrowdContsant.MESSAGE_LOGIN_FAILED);
		}
		return admin;
	}

}
