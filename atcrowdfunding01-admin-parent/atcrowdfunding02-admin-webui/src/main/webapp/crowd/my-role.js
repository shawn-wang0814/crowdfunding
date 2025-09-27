/**
 * 显示角色信息.
 */
function generatePageInfo(){
 let result = $.ajax({
		url:"role/get/page/info.json",
		type:"POST",
		dataType:"json",
		data:{
			pageSize:window.pageSize,
			pageNum:window.pageNum,
			keyword:window.keyword
		},
		async:false,
		
		/*success:function(ajaxResult){
			return ajaxResult;
		},
		error: function(){
			console.error("access failed");
			const container = document.getElementById("rolePageBody");
			if(container){
				container.innerHTML = "<tr><td colspan='4'>access failed do a again</td></tr>";
			}
			return;
		}*/
		
	});
	console.log(result.status)
	if(result.status != "200"){
		console.log("access failed");
		document.getElementById("rolePageBody").textContent = "request failed!";
		return;
	}
	const ajaxResult = result.responseJSON;
	if(ajaxResult.result != "SUCCESS"){
		console.log("access failed");
		document.getElementById("rolePageBody").textContent = "request failed!";
		return;
	}
	fillRoleTable(ajaxResult)
}

function fillRoleTable(ajaxResult){
	$("#rolePageBody").empty();
	$("#Pagination").empty();
	const roleList = ajaxResult.data.list;
	
	if(roleList == null || roleList.length == 0){
		console.log("there is no data!");
		document.getElementById("rolePageBody").value = "there is no data!";
	}
	for(var i = 0;i<roleList.length;i++){
		var trStart = "<tr>";
		var trEnd  ="</tr>";
		var tdNum = "<td>" + roleList[i].id +"</td>";
		var tdCheckBox = "<td><input type='checkbox' class='itemBox' id ='" + roleList[i].id +"'/></td>";
		var tdRoleName = "<td>" + roleList[i].name + "</td>";
		var tdOperation = "<td><button type='button' class='btn btn-success btn-xs'><i class=' glyphicon glyphicon-check'></i></button><button id='"
		+ roleList[i].id +"'"+"type='button' class='btn btn-primary btn-xs pencilBtn'><i class=' glyphicon glyphicon-pencil'></i></button> <button id='"
		 + roleList[i].id +"'' type='button' class='btn btn-danger btn-xs removeBtn'><i class=' glyphicon glyphicon-remove'></i></button></td>"
		var jspcontent = trStart + tdNum + tdCheckBox + tdRoleName + tdOperation + trEnd
		$("#rolePageBody").append(jspcontent);
		
	}
	generateNavigator(ajaxResult);
	
  }
  
  function generateNavigator(ajaxResult){
	const tatol = ajaxResult.data.total;
	var properties ={
		    "num_edge_entries": 3,
			"num_display_entries": 5,
			"callback": paginationCallBack,
			"items_per_page": ajaxResult.data.pageSize,
			"current_page": ajaxResult.data.pageNum - 1,
			"prev_text": "prev",
			"next_text": "next"
  	}
	$("#Pagination").pagination(tatol,properties);
  }
  function paginationCallBack(pageIndex,jQuery){
  	window.pageNum = pageIndex + 1;
  	generatePageInfo();
  	return false;
  }