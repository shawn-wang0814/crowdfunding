/**
 * 显示角色信息.
 */
function generatePageInfo(){
  const ajaxResult= $.ajax({
		url:"/role/get/page/info.json",
		type:"POST",
		dataType:"json",
		contentType:"application/json;charset=UTF-8",
		data:{
			pageSize:window.pigeSize,
			pageNum:window.pigaNum,
			keyword:window.keyword
		}
	})
	
	fillRoleTable(ajaxResult);
	
}

function fillRoleTable(ajaxResult){
	if(ajaxResult.status != 200){
		console.log("请求失败!");
		document.getElementById("rolePageBody").value = "请求失败!";
		return;
	}
	const roleList = ajaxResult.list;
	if(roleList == null || roleList.isEmpty){
		console.log("没有查询到数据!");
		document.getElementById("rolePageBody").value = "请求失败!";
	}
	const container = document.getElementById("rolePageBody")
	for(const i = 0;i<roleList.length;i++){
		const trStart = "<tr>";
		const trEnd  ="</tr>";
		const tdNum = "<td>" + i +"</td>";
		const tdCheckBox = "<td><input type='checkbox' class='itemBox' id ='>" + roleList[i].id +"'/></td>";
		const tdRoleName = "<td>" + roleList[i].name + "</td>";
		const tdOperation = "<td><button type='button' class='btn btn-success btn-xs'><i class=' glyphicon glyphicon-check'></i></button><button id='"
		+ roleList[i].id +"'"+"type='button' class='btn btn-primary btn-xs pencilBtn'><i class=' glyphicon glyphicon-pencil'></i></button> <button id='"
		 + roleList[i].id +"'' type='button' class='btn btn-danger btn-xs removeBtn'><i class=' glyphicon glyphicon-remove'></i></button></td>"
		const jspcontent = trStart + tdNum + tdCheckBox + tdRoleName + tdOperation + trEnd
		container.insertAdjacentHTML("beforeend",jspcontent);
		
	}
	
  }