
<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.bean.FacultyBean"%>
<%@page import="in.co.rays.proj4.controller.FacultyListCtl"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Faculty List</title>
</head>
<body>

	<%@ include file="Header.jsp"%>

	<%
	List<FacultyBean> list = ServletUtility.getList(request);

	List<FacultyBean> nextList = (List<FacultyBean>) request.getAttribute("nextList");

	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);

	int index = (pageNo - 1) * pageSize + 1;

	Iterator<FacultyBean> it = list.iterator();
	%>

	<div align="center">

		<h1>Faculty List</h1>

		<form action="<%=ORSView.FACULTY_LIST_CTL%>" method="post">

			<input type="hidden" name="pageNo" value="<%=pageNo%>">

			<table>

				<tr>
					<th>Email</th>
					<td><input type="text" name="email"
						placeholder="Search By Faculty Email"></td>

					<td><input type="submit" name="operation"
						value="<%=FacultyListCtl.OP_SEARCH%>"></td>
				</tr>

			</table>

			<br>

			<table border="1" width="100%">

				<tr>
					<th>S.No.</th>
					<th>College Name</th>
					<th>First Name</th>
					<th>Last Name</th>
					<th>Email</th>
					<th>Mobile No</th>
					<th>Address</th>
					<th>Gender</th>
					<th>DOB</th>
				</tr>

				<%
				while (it.hasNext()) {
					FacultyBean bean = it.next();
				%>

				<tr>
					<td><%=index++%></td>
					<td><%=bean.getCollegeName()%></td>
					<td><%=bean.getFirstName()%></td>
					<td><%=bean.getLastName()%></td>
					<td><%=bean.getEmail()%></td>
					<td><%=bean.getMobileNo()%></td>
					<td><%=bean.getAddress()%></td>
					<td><%=bean.getGender()%></td>
					<td><%=bean.getDob()%></td>
				</tr>

				<%
				}
				%>

			</table>

			<table width="100%">
				<tr>
					<td><input type="submit" name="operation"
						value="<%=FacultyListCtl.OP_PREVIOUS%>"
						<%=pageNo <= 1 ? "disabled" : ""%>></td>

					<td align="right"><input type="submit" name="operation"
						value="<%=FacultyListCtl.OP_NEXT%>"
						<%=nextList.size() == 0 ? "disabled" : ""%>></td>
				</tr>
			</table>

		</form>

	</div>

</body>
</html>
