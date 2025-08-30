package com.atguigu.crowd.mvc.handler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.atguigu.crowd.constant.CrowdContsant;
import com.atguigu.crowd.entity.Admin;
import com.atguigu.crowd.service.api.AdminService;

import jakarta.servlet.http.HttpSession;
@Controller
public class AdminHandler {
	
	@Autowired
	private AdminService adminService;
	
	@RequestMapping("/admin/do/login.html")
	public String doLogin(@RequestParam("loginAcct") String loginAcct,
			@RequestParam("userPswd") String userPswd,
			HttpSession session) {
		
		Admin admin = adminService.getAdminByLoginAcct(loginAcct, userPswd);
		session.setAttribute(CrowdContsant.ATTR_NAME_LOGIN_ADMIN, admin);
		
		return "redirect:/admin/to/admin/page.html";
		
	}
	public String doLogout(HttpSession session) {
		session.invalidate();
		return "redirect:/admin/to/login/page.html";
	}
}
