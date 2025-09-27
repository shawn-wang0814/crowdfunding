/**
 * 
 */
function generatePage(){
	
}

function getPageInfo(){
	var ajaxResult = $.ajax({
		url: "/role/get/page/info.json",
		type: "post",
		data:{
			pageNum:window.pageNum,
			pageSize:window.pageSize,
			keyword:window.keyword
		},
		async:"false",
		dataType:"json",
	})
	console.log(ajaxResult);
	if(ajaxResult.status != 200){
		layer.msg("失败!响应状态码="+statusCode+"说明信息="+ajaxResult.statusText);
		return null;
	}
	
	var resultEntity = ajaxResult.responseJSON;
	var result = resultEntity.result;
	if(result == "FAILED"){
		layer.msg(resultEntity.message)
		return null;
	}
	
	var pageInfo = resultEntity.data;
	return pageInfo;
}

function fillPageBox(pageInfo){
	$("#rolePageBody").empty();
	$("#Pagination").empty();
	if(pageInfo == null || pageInfo == undefined || pageInfo.list == null || pageInfo.list.size==0){
		$("#rolePageBody").append("<tr><td colspan='4' align='center'>NO DATA</td></tr>");
		return null;
	}
	
	for(var i=1;i<=pageInfo.list.length;i++){
		var role = pageInfo.list[i-1];
		var roleId = role.id;
		var roleName = role.name;
		var numberTd = "<td>"+i+"</td>";
		var checkboxTd = "<td><input id='"+roleId+"'type='checkbox' class='itemBox'></td>";
		var roleNameTd = "<td>" +roleName + "</td>"
		var checkBtn = "<button type='button' class='btn btn-success btn-xs'><i class='glyhpcion glyphicon-check'></i></button>";
		var pencilBtn = "<button id='"+roleId+"' type='button' class='btn btn-primary btn-xs pencilBtn'><i class=' glyphicon glyphicon-pencil'></i></button>";
		var removeBtn = "<button id='"+roleId+"' type='button' class='btn btn-primary btn-xs pencilBtn'><i class=' glyphicon glyphicon-pencil'></i></button>";
		var buttonTd = "<td>" +checkBtn + " "+ pencilBtn + " "+ removeBtn+"</td>";
		var tr ="<tr>" +numberTd + checkboxTd+roleNameTd+buttonTd+"</tr>";
		$("#rolePageBody").append(tr);
	}
	generateNavigator(pageInfo);
}
function generateNavigator(pageInfo){
	var totalRecord = pageInfo.total;
	var properties ={
		    "num_edge_entries": 3,
			"num_display_entries": 5,
			"callback": paginationCallBack,
			"items_per_page": pageInfo.pageSize,
			"current_page": pageInfo.pageNum - 1,
			"prev_text": "上一页",
			"next_text": "下一页"
	}
	$("#Pagination").pagination(totalRecord, properties);
	
}
function paginationCallBack(pageIndex, jQuery) {
	
	// 修改window对象的pageNum属性
	window.pageNum = pageIndex + 1;
	
	// 调用分页函数
	generatePage();
	
	// 取消页码超链接的默认行为
	return false;
	}
