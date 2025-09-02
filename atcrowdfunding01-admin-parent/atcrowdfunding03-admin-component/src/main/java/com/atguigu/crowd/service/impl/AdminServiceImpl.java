package com.atguigu.crowd.service.impl;

import java.security.KeyStore.LoadStoreParameter;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.atguigu.crowd.constant.CrowdContsant;
import com.atguigu.crowd.entity.Admin;
import com.atguigu.crowd.entity.AdminExample;
import com.atguigu.crowd.entity.AdminExample.Criteria;
import com.atguigu.crowd.exception.LoginAcctAlreadyInUseForUpdateException;
import com.atguigu.crowd.exception.LoginFailedException;
import com.atguigu.crowd.mapper.AdminMapper;
import com.atguigu.crowd.service.api.AdminService;
import com.atguigu.crowd.util.CrowdUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

@Service
public class AdminServiceImpl implements AdminService {
	
	@Autowired
	private AdminMapper adminMapper;
	private Logger logger = LoggerFactory.getLogger(AdminServiceImpl.class);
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

	@Override
	public PageInfo<Admin> getPageInfo(String keyword, Integer pageNum, Integer pageSize) {
		// TODO Auto-generated method stub
		
		PageHelper.startPage(pageNum,pageSize);
		List<Admin> list = adminMapper.selectAdminByKeyword(keyword);
		return new PageInfo<Admin>(list);
	}

	@Override
	public void addAdmin(Admin admin) {
		// TODO Auto-generated method stub
		LocalDateTime localDateTime = LocalDateTime.now();
		DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		String localDatetime = localDateTime.format(ofPattern);
		admin.setCreateTime(localDatetime);
		admin.setUserPswd(CrowdUtil.md5(admin.getUserPswd()));
		try {
			adminMapper.insert(admin);
			
		} catch (Exception e) {
			// TODO: handle exception
			
		}
	}

	@Override
	public Admin getAdminById(Integer id) {
		// TODO Auto-generated method stub
		Admin admin = adminMapper.selectByPrimaryKey(id);
		return admin;
	}

	@Override
	public void updateAdmin(Admin admin) {
		// TODO Auto-generated method stub
		try {
			adminMapper.updateByPrimaryKeySelective(admin);
		} catch (Exception e) {
			e.printStackTrace();
			
			logger.info("异常全类名="+e.getClass().getName());
			
			if(e instanceof DuplicateKeyException) {
				throw new LoginAcctAlreadyInUseForUpdateException(CrowdContsant.MESSAGE_LOGIN_ACCT_ALREADY_IN_USE);
			}
		}
	}

	@Override
	public void deleteAdminById(Integer id) {
		// TODO Auto-generated method stub
		adminMapper.deleteByPrimaryKey(id);
	}


}
