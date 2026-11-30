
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

		<form action="<%=ORSView.MARKSHEET_LIST_CTL%>" method="post">

			<input type="hidden" name="pageNo" value="<%=pageNo%>">

			<table>

				<tr>
					<td>Roll No</td>
					<td><input type="text" name="rollNo"
						placeholder="Enter Roll No"></td>

					<td>Student ID</td>
					<td><input type="text" name="studentId"
						placeholder="Enter Student ID"></td>

					<td>Name</td>
					<td><input type="text" name="name" placeholder="Enter Name">
					</td>

					<td><input type="submit" name="operation"
						value="<%=MarksheetListCtl.OP_SEARCH%>"></td>
				</tr>

			</table>

			<table border="1" width="100%">

				<tr>
					<th>S.No.</th>
					<th>Roll No</th>
					<th>Student ID</th>
					<th>Name</th>
					<th>Physics</th>
					<th>Chemistry</th>
					<th>Maths</th>
				</tr>

				<%
				while (it.hasNext()) {
					MarksheetBean bean = it.next();
				%>

				<tr>
					<td><%=index++%></td>
					<td><%=bean.getRollNo()%></td>
					<td><%=bean.getStudentId()%></td>
					<td><%=bean.getName()%></td>
					<td><%=bean.getPhysics()%></td>
					<td><%=bean.getChemistry()%></td>
					<td><%=bean.getMaths()%></td>
				</tr>

				<%
				}
				%>

			</table>

			<table>
				<tr>
					<td><input type="submit" name="operation" value="Previous"
						<%=pageNo <= 1 ? "disabled" : ""%>></td>

					<td><input type="submit" name="operation" value="Next"
						<%=nextList == null || nextList.isEmpty() ? "disabled" : ""%>>
					</td>
				</tr>
			</table>

		</form>

	</div>

</body>
</html>
