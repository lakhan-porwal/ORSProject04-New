
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.bean.MarksheetBean"%>
<%@page import="in.co.rays.proj4.controller.MarksheetListCtl"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Marksheet List</title>
</head>
<body>

	<%@ include file="Header.jsp"%>

	<%
	List<MarksheetBean> list = ServletUtility.getList(request);

	List<MarksheetBean> nextList = (List<MarksheetBean>) request.getAttribute("nextList");

	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);

	int index = (pageNo - 1) * pageSize + 1;

	Iterator<MarksheetBean> it = list.iterator();
	%>

	<div align="center">

		<h1>Marksheet List</h1>
		<h3 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h3>
		<h3 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h3>

		<form action="<%=ORSView.MARKSHEET_LIST_CTL%>" method="post">

			<input type="hidden" name="pageNo" value="<%=pageNo%>">

			<table>

				<tr>
					<td>Roll No</td>
					<td><input type="number" name="rollNo"
						placeholder="Search by RollNo"></td>

					<td>Student ID</td>
					<td><input type="text" name="studentId"
						placeholder="Search by StudentID"></td>

					<td>Name</td>
					<td><input type="text" name="name"
						placeholder="Search by Name"></td>

					<td><input type="submit" name="operation"
						value="<%=MarksheetListCtl.OP_SEARCH%>"></td>
				</tr>

			</table>

			<table border="1" width="100%">

				<tr>

					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">select
						all</th>

					<th>S.No.</th>
					<th>Roll No</th>
					<th>Student ID</th>
					<th>Name</th>
					<th>Physics</th>
					<th>Chemistry</th>
					<th>Maths</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {
					MarksheetBean bean = it.next();
				%>

				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getRollNo()%></td>
					<td><%=bean.getStudentId()%></td>
					<td><%=bean.getName()%></td>
					<td><%=bean.getPhysics()%></td>
					<td><%=bean.getChemistry()%></td>
					<td><%=bean.getMaths()%></td>
					<td><a href="<%=ORSView.MARKSHEET_CTL + "?id=" + bean.getId()%>">Edit</a></td>
				</tr>

				<%
				}
				%>

			</table>

			<table width="100%">
				<tr>
					<td><input type="submit" name="operation"
						value="<%=MarksheetListCtl.OP_PREVIOUS%>"
						<%=pageNo <= 1 ? "disabled" : ""%>></td>

					<td align="center"><input type="submit" name="operation"
						value="<%=MarksheetListCtl.OP_DELETE%>"></td>

					<td align="right"><input type="submit" name="operation"
						value="<%=MarksheetListCtl.OP_NEXT%>"
						<%=nextList.size() == 0 ? "disabled" : ""%>></td>
				</tr>
			</table>

		</form>

	</div>

</body>
</html>
