<%@page import="in.co.rays.proj4.controller.LibraryCtl"%>
<%@page import="in.co.rays.proj4.controller.LibraryListCtl"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.LibraryBean"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Library List</title>
</head>

<body>

	<%
	List<LibraryBean> list = ServletUtility.getList(request);

	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;

	Iterator<LibraryBean> it = list.iterator();

	List<LibraryBean> nextList = (List<LibraryBean>) request.getAttribute("nextList");
	%>

	<%@include file="Header.jsp"%>

	<div align="center">

		<h1>Library List</h1>

		<h3 style="color: red">
			<%=ServletUtility.getErrorMessage(request)%>
		</h3>

		<h3 style="color: green">
			<%=ServletUtility.getSuccessMessage(request)%>
		</h3>

		<form action="<%=ORSView.LIBRARY_LIST_CTL%>" method="post">

			<input type="hidden" name="pageNo" value="<%=pageNo%>">

			<table>
				<tr>
					<th>Library Name</th>
					<td><input type="text" name="libraryName" value=""
						placeholder="Search by library name"></td>

					<th>Address</th>
					<td><input type="text" name="address" value=""
						placeholder="Search by address"></td>

					<td><input type="submit" name="operation"
						value="<%=LibraryListCtl.OP_SEARCH%>"></td>
				</tr>
			</table>

			<table border="1px" width="100%">

				<tr>
					<th><input type="checkbox"
						onclick="document.querySelectorAll('input[name=ids]').forEach(c=>c.checked=this.checked)">
						Select All</th>

					<th>S No.</th>
					<th>Library Name</th>
					<th>Address</th>
					<th>Total Books</th>
					<th>Contact No</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {

					LibraryBean bean = it.next();
				%>

				<tr align="center">

					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>

					<td><%=index++%></td>

					<td><%=bean.getLibraryName()%></td>

					<td><%=bean.getAddress()%></td>

					<td><%=bean.getTotalBooks()%></td>

					<td><%=bean.getContactNo()%></td>

					<td><a href="<%=ORSView.LIBRARY_CTL + "?id=" + bean.getId()%>">
							Edit </a></td>

				</tr>

				<%
				}
				%>

			</table>

			<table width="100%">

				<tr>

					<td><input type="submit" name="operation"
						<%=pageNo == 1 ? "disabled" : ""%>
						value="<%=LibraryListCtl.OP_PREVIOUS%>"></td>

					<td align="center"><input type="submit" name="operation"
						value="<%=LibraryListCtl.OP_DELETE%>"></td>

					<td align="right"><input type="submit" name="operation"
						<%=nextList == null || nextList.size() == 0 ? "disabled" : ""%>
						value="<%=LibraryListCtl.OP_NEXT%>"></td>

				</tr>

			</table>

		</form>

	</div>

</body>
</html>
