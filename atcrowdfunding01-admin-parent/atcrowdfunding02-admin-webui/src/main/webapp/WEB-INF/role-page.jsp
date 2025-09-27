<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<%@include file="/WEB-INF/include-head.jsp"%>
<link rel="stylesheet" href="css/pagination.css" />
<script type="text/javascript" src="jquery/jquery.pagination.js"></script>
<script type="text/javascript"  charset="UTF-8"  src="crowd/my-role.js"></script>
<script type="text/javascript">
$(function(){
	window.pageSize = 5;
	window.pageNum =1;
	window.keyword = "";
	generatePageInfo();
	
	$("#searchBtn").click(function(){
		window.keyword = document.getElementById("keywordInput").value;
		console.log(window.keyword);
		generatePageInfo();
	});
	
	$("#showAddModalBtn").click(function(){
		$("#addModal").modal("show");
	})
	$("#saveRoleBtn").click(function(){
		var roleName =$.trim($("#addModal [name=roleName]").val());
		if(roleName === null){
			layer.msg("角色名称不能为空!")
			event.preventDefault();
			return false;
		}
		$.ajax({
			url:"role/get/page/add.json",
			type:"POST",
			data:{
				roleName:roleName
			},
			dataType:"json",
			success:function(res){
				if(res.result === "SUCCESS"){
				layer.msg("创建角色成功!")					
				generatePageInfo()
				}
				if(res.result === "FAILED"){
					layer.msg("创建角色失败!")
				}
			},
			error:function(res){
				console.log(res.status + res.statusText)
			}
		})
		
		// 关闭模态框
		$("#addModal").modal("hide");
		
		// 清理模态框
		$("#addModal [name=roleName]").val("");
	});
	
	$("#batchRemoveBtn").click(function(){
		const checkboxes = document.querySelectorAll(".itemBox:checked");
		const checkIds = [];
		checkboxes.forEach(function(checkbox){
			checkIds.push(checkbox.id);
		})
		const count = checkIds.length;
	    // ✅ 手动构建 form data，确保 idList 被发送
	    const formData = new URLSearchParams();
	    var i = 0;
	    checkIds.forEach(id => {
	        formData.append("idList", id);
	        i++;
	    });
		if(checkIds.length === 0){
			layer.msg("请选择要删除的数据!");
			return false;
		};
		$.ajax({
			url:"role/get/page/deletes.json",
			type:"POST",
			data:formData.toString(),
			success:function(res){
				layer.msg("删除成功,删除掉:"+i+"条数据!");
				generatePageInfo();
			},
			error:function(res){
				layer.msg(res.status + res.statusText);
			}
		})
		
	});
	$("#rolePageBody").on("click",".pencilBtn",function(){
		$("#editModal").modal("show");
		const roleName = $(this).parent().prev().text();
		window.roleId = this.id;
		$("#editModal [name=roleName]").val(roleName);
	});
	$("#updateRoleBtn").click(function(){
		var roleName = $("#editModal [name=roleName]").val();
		$.ajax({
			url:"role/get/page/update.json",
			type:"POST",
			data:{
				id:window.roleId,
				roleName:roleName
			},
			success:function(res){
				layer.msg("修改成功!");
				generatePageInfo();
			},
			error:function(res){
				layer.msg(res.status+res.statusText);
			}
			
		})
		// ③关闭模态框
		$("#editModal").modal("hide");	
		});
	$("#rolePageBody").on("click",".removeBtn",function(){
		$("#confirmModal").modal("show");
		const roleName = $(this).parent().prev().text();
		$("#roleNameDiv").text(roleName);
		window.roleId = $(this).attr("id");
		console.log(window.roleId);
	
	});
	$("#removeRoleBtn").click(function(){
		$.ajax({
			url:"role/get/page/delete.json",
			type:"POST",
			data:{
				id:window.roleId
			},
			success:function(res){
				layer.msg("删除成功!");
				generatePageInfo();
			},
			error:function(res){
				layer.msg(res.status +" "+res.statusText);
			}
		})
		$("#confirmModal").modal("hide");
	})

	
})
</script>
<body>

	<%@ include file="/WEB-INF/include-nav.jsp"%>
	<div class="container-fluid">
		<div class="row">
			<%@ include file="/WEB-INF/include-sidebar.jsp"%>
			<div class="col-sm-9 col-sm-offset-3 col-md-10 col-md-offset-2 main">
				<div class="panel panel-default">
					<div class="panel-heading">
						<h3 class="panel-title">
							<i class="glyphicon glyphicon-th"></i> 数据列表
						</h3>
					</div>
					<div class="panel-body">
						<form class="form-inline" role="form" style="float: left;">
							<div class="form-group has-feedback">
								<div class="input-group">
									<div class="input-group-addon">查询条件</div>
									<input id="keywordInput" class="form-control has-success" type="text"
										placeholder="请输入查询条件">
								</div>
							</div>
							<button id="searchBtn" type="button" class="btn btn-warning">
								<i class="glyphicon glyphicon-search"></i> 查询
							</button>
						</form>
						<button id="batchRemoveBtn" type="button" class="btn btn-danger"
							style="float: right; margin-left: 10px;">
							<i class=" glyphicon glyphicon-remove"></i> 删除
						</button>
						<button 
							type="button" 
							id="showAddModalBtn" class="btn btn-primary"
							style="float: right;">
							<i class="glyphicon glyphicon-plus"></i> 新增
						</button>
						<br>
						<hr style="clear: both;">
						<div class="table-responsive">
							<table class="table  table-bordered">
								<thead>
									<tr>
										<th width="30">#</th>
										<th width="30"><input id="summaryBox" type="checkbox"></th>
										<th>名称</th>
										<th width="100">操作</th>
									</tr>
								</thead>
								<tbody id="rolePageBody"></tbody>
								<tfoot>
									<tr>
										<td colspan="6" align="center">
											<div id="Pagination" class="pagination"><!-- 这里显示分页 --></div>
										</td>
									</tr>
								</tfoot>
							</table>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	
	<%@include file="/WEB-INF/modal-role-add.jsp" %>
	<%@include file="/WEB-INF/modal-role-edit.jsp" %>
	<%@include file="/WEB-INF/modal-role-confirm.jsp" %>
</body>
</html>