<!DOCTYPE html>
<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@page import="in.co.rays.proj4.bean.StudentBean"%>
<%@page import="java.util.List"%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@ include file="Header.jsp"%>


	<%
	List<StudentBean> list = ServletUtility.getList(request);

	List<StudentBean> nextList = (List<StudentBean>) request.getAttribute("nextList");

	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);

	int index = (pageNo - 1) * pageSize + 1;

	Iterator<StudentBean> it = list.iterator();
	%>

	<div align="center">

		<h1>Student List</h1>

		<h3 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h3>
		<h3 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h3>

		<form action="<%=ORSView.STUDENT_LIST_CTL%>" method="post">

			<input type="hidden" name="pageNo" value="<%=pageNo%>">

			<table>

				<tr>
					<td>FirstName</td>
					<td><input type="text" name="firstName"
						placeholder="Search by firstName"></td>

					<td>Email</td>
					<td><input type="email" name="email"
						placeholder="Search by email"></td>

					<td>CollegeName</td>
					<td><input type="text" name="collegeName"
						placeholder="Search by CollegeName"></td>

					<td><input type="submit" name="operation"
						value="<%=StudentListCtl.OP_SEARCH%>"></td>
				</tr>

			</table>

			<table border="1px" width="100%">

				<tr>

					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">select
						all</th>

					<th>S.No.</th>
					<th>FirstName</th>
					<th>LastName</th>
					<th>Dob</th>
					<th>MobileNo</th>
					<th>Email</th>
					<th>CollegeId</th>
					<th>CollegeName</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {
					StudentBean bean = it.next();
				%>

				<tr align="center">
					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>
					<td><%=index++%></td>
					<td><%=bean.getFirstName()%></td>
					<td><%=bean.getLastName()%></td>
					<td><%=bean.getDob()%></td>
					<td><%=bean.getMobileNo()%></td>
					<td><%=bean.getEmail()%></td>
					<td><%=bean.getCollegeId()%></td>
					<td><%=bean.getCollegeName()%></td>
					<td><a href="<%=ORSView.STUDENT_CTL + "?id=" + bean.getId()%>">Edit</a></td>
				</tr>

				<%
				}
				%>

			</table>

			<table width="100%">
				<tr>
					<td><input type="submit" name="operation"
						value="<%=StudentListCtl.OP_PREVIOUS%>"
						<%=pageNo <= 1 ? "disabled" : ""%>></td>

					<td align="center"><input type="submit" name="operation"
						value="<%=StudentListCtl.OP_DELETE%>"></td>

					<td align="right"><input type="submit" name="operation"
						value="<%=StudentListCtl.OP_NEXT%>"
						<%=nextList.size() == 0 ? "disabled" : ""%>></td>
				</tr>
			</table>

		</form>

	</div>


</body>
</html>