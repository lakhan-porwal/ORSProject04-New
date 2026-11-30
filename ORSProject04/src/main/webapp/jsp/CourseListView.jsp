<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@page import="in.co.rays.proj4.bean.CourseBean"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
<%@page import="in.co.rays.proj4.controller.CourseListCtl"%>
<%@page import="java.util.List"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Course List</title>
</head>
<body>

	<%
	List<CourseBean> list = ServletUtility.getList(request);

	List<CourseBean> nextList = (List<CourseBean>) request.getAttribute("nextList");

	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;

	Iterator<CourseBean> it = list.iterator();
	%>

	<%@ include file="Header.jsp"%>

	<div align="center">
	
	<h1>Course list</h1>

		<form action="<%=ORSView.COURSE_LIST_CTL%>" method="post">
		<input type="hidden" name="pageNo" value="<%=pageNo%>">

			<table>
				<tr>
					<th>Name</th>
					<td><input type="text" name="name"
						placeholder="Search by name"></td>
					<td><input type="submit" name="operation"
						value="<%=CourseListCtl.OP_SEARCH%>"></td>
				</tr>
			</table>

			<table width="100%" border="1">
				<tr>
					<th>S NO.</th>
					<th>Name</th>
					<th>Description</th>
					<th>Duration</th>
				</tr>

				<%
				while (it.hasNext()) {
					CourseBean bean = it.next();
				%>

				<tr align="center">
					<td><%=index++%></td>
					<td><%=bean.getName()%></td>
					<td><%=bean.getDescription()%></td>
					<td><%=bean.getDuration()%></td>
				</tr>

				<%
				}
				%>

			</table>

			<table width="100%">
				<tr>
					<td><input type="submit" name="operation"
						<%=pageNo == 1 ? "disabled" : ""%>
						value="<%=CourseListCtl.OP_PREVIOUS%>"></td>

					<td align="right"><input type="submit" name="operation"
						<%=nextList.size() == 0 ? "disabled" : ""%>
						value="<%=CourseListCtl.OP_NEXT%>"></td>
				</tr>
			</table>

		</form>

	</div>

</body>
</html>
