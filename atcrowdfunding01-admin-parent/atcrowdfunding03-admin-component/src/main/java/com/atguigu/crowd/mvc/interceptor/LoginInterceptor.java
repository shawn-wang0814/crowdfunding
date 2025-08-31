package com.atguigu.crowd.mvc.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import com.atguigu.crowd.constant.CrowdContsant;
import com.atguigu.crowd.entity.Admin;
import com.atguigu.crowd.exception.AccessForbiddenException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginInterceptor implements HandlerInterceptor {
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		// TODO Auto-generated method stub
		//1.通过request对象获取Session对象.
		HttpSession session = request.getSession();
		Admin admin = (Admin)session.getAttribute(CrowdContsant.ATTR_NAME_LOGIN_ADMIN);
		
		if(admin == null) {
			throw new AccessForbiddenException(CrowdContsant.MESSAGE_ACCESS_FORBIDEN);
		}
		
		return true;
	}
}
