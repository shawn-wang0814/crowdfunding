package com.atguigu.crowd.mvc.handler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.atguigu.crowd.entity.Role;
import com.atguigu.crowd.service.api.RoleService;
import com.atguigu.crowd.util.ResultEntity;
import com.github.pagehelper.PageInfo;
@Controller
public class RoleHandler {
	
	@Autowired
	RoleService roleService;
	@ResponseBody
	@RequestMapping(value = "/role/get/page/info.json",produces = "application/json;charset=UTF-8" )
	public ResultEntity<PageInfo<Role>> getPageInfo(
			@RequestParam(value = "pageNum",defaultValue = "1") Integer pageNum,
			@RequestParam(value = "pageSize",defaultValue = "2") Integer pageSize,
			@RequestParam(value = "keyword",defaultValue = "") String keyword
			) {
		PageInfo<Role> pageInfo = roleService.getPageInfo(pageNum, pageSize, keyword);
		
		return ResultEntity.successWithData(pageInfo);
	}
	
	@RequestMapping(value = "/role/get/page/add.json",
			method = RequestMethod.POST,
			produces = "application/json;charset=UTF-8")
	public String addRoleInfo(@RequestParam("roleName") String roleName) {
		roleService.createRole(roleName);
		return "redirect:/role/get/page/info.json";
	}
	@RequestMapping(value = "/role/get/page/deletes.json",
			method = RequestMethod.POST)
	public String deleteRoles(@RequestParam("idList")List<String> idList) {
		roleService.deleteRoles(idList);
		return "redirect:/role/get/page/info.json";
	}
	
	@RequestMapping(value = "/role/get/page/update.json",method = RequestMethod.POST)
	public String upateRole(@RequestParam("id")String id,@RequestParam("roleName")String roleName) {
		Role role = new Role();
		role.setId(Integer.parseInt(id));
		role.setName(roleName);
		roleService.updateRole(role);
		return "redirect:/role/get/page/info.json";
	}
	
	@RequestMapping(value = "/role/get/page/delete.json",
			method = RequestMethod.POST)
	public String deleteRole(@RequestParam("id")String id) {
		roleService.deleteRole(Integer.parseInt(id));
		return "redirect:/role/get/page/info.json";
	}
}
