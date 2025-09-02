package com.atguigu.crowd.mvc.handler;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.atguigu.crowd.constant.CrowdContsant;
import com.atguigu.crowd.entity.Admin;
import com.atguigu.crowd.exception.LoginAcctAlreadyInUseException;
import com.atguigu.crowd.service.api.AdminService;
import com.atguigu.crowd.util.CrowdUtil;
import com.github.pagehelper.PageInfo;

import jakarta.servlet.http.HttpSession;
@Controller
public class AdminHandler {
	
	@Autowired
	private AdminService adminService;
	
	@RequestMapping("admin/update.html")
	public String updateAdmin(Admin admin,
			@RequestParam("pageNum") String pageNum,
			@RequestParam("keyword") String keyword
			) {
		adminService.updateAdmin(admin);
	    return "redirect:/admin/get/page.html?pageNum="+pageNum+"&keyword="+keyword;
	}
	
	
	@RequestMapping("edit.html")
	public String forwardUpdateAdmin(@RequestParam("adminId")Integer adminId,ModelMap modelMap) {
		Admin admin = adminService.getAdminById(adminId);
		modelMap.addAttribute(CrowdContsant.ATTR_NAME_EDIT_ADMIN,admin);
		return "admin-edit";
	}
	
	@RequestMapping("admin/save.html")
	public String addAdmin(@RequestParam("loginAcct") String loginAcct,
			@RequestParam("userPswd")String userPswd,
			@RequestParam("userName")String userName,
			@RequestParam("email")String email,
			ModelMap modelMap
			) throws LoginAcctAlreadyInUseException{
	 Admin admin = new Admin(null, loginAcct, userPswd, userName, email, null);
	 adminService.addAdmin(admin);
	 
	return "redirect:/admin/get/page.html?pageNum="+Integer.MAX_VALUE;
   }
	
	
	@RequestMapping("/admin/get/page.html")
	public String getPageInfo(@RequestParam(value="keyword",defaultValue = "") String kewword,
			@RequestParam(value = "pageNum",defaultValue = "1") Integer pageNum,
			@RequestParam(value = "pageSize",defaultValue = "5") Integer pageSize,
			ModelMap modelMap
			) {
		PageInfo<Admin> pageInfo = adminService.getPageInfo(kewword, pageNum, pageSize);
		modelMap.addAttribute(CrowdContsant.ATTR_NAME_PAGE_INFO,pageInfo);
		
	   return "admin-page";
		
	};
	
	@RequestMapping("/admin/do/login.html")
	public String doLogin(@RequestParam("loginAcct") String loginAcct,
			@RequestParam("userPswd") String userPswd,
			HttpSession session) {
		
		Admin admin = adminService.getAdminByLoginAcct(loginAcct, userPswd);
		session.setAttribute(CrowdContsant.ATTR_NAME_LOGIN_ADMIN, admin);
		
		return "redirect:/admin/to/admin/page.html";
		
	}
	@RequestMapping("/admin/do/logout.html")
	public String doLogout(HttpSession session) {
		session.invalidate();
		return "redirect:/admin/to/login/page.html";
	}
	
	@PostMapping("/admin/do/delete.html")
	public String deleteAdminById(	@RequestParam("adminId") Integer adminId,
			@RequestParam("pageNum") Integer pageNum,
			@RequestParam("keyword") String keyword) {
		adminService.deleteAdminById(adminId);
		return "redirect:/admin/get/page.html?pageNum="+pageNum+"&keyword="+keyword;
	}
	
}
