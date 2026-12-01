<%@page import="in.co.rays.proj4.controller.MarksheetCtl"%>
<%@page import="java.util.Iterator"%>
<%@page import="in.co.rays.proj4.bean.MarksheetBean"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	List<MarksheetBean> list = ServletUtility.getList(request);
	List<MarksheetBean> nextList = (List<MarksheetBean>) request.getAttribute("nextList");
	int pageNo = ServletUtility.getPageNo(request);
	int pageSize = ServletUtility.getPageSize(request);
	int index = (pageNo - 1) * pageSize + 1;
	Iterator<MarksheetBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">


		<form action="<%=ORSView.MARKSHEET_LIST_CTL%>" method="post">
			<input type="hidden" name="pageNo" value="<%=pageNo%>">

			<table>
				<tr>
					<th>Roll No.</th>
					<td><input type="number" name="rollNo"
						placeholder="search by roll no" value=""></td>

					<th>Name</th>
					<td><input type="text" name="name" value=""
						placeholder="search by name"><input type="submit"
						name="operation" value="<%=MarksheetCtl.OP_SEARCH%>"></td>
				</tr>
			</table>
			<table border="1px" width="100%">
				<tr>
					<th>S No.</th>
					<th>Roll No.</th>
					<th>Name</th>
					<th>Physics</th>
					<th>Chemistry</th>
					<th>Maths</th>
				</tr>
				<%
				while (it.hasNext()) {
					MarksheetBean bean = it.next();
				%>
				<tr align="center">
					<th><%=index++%></th>
					<th><%=bean.getRollNo()%></th>
					<th><%=bean.getName()%></th>
					<th><%=bean.getPhysics()%></th>
					<th><%=bean.getChemistry()%></th>
					<th><%=bean.getMaths()%></th>
				</tr>

				<%
				}
				%>

			</table>

			<table width="100%">

				<tr>
					<td><input type="submit" name="operation"
						<%=pageNo == 1 ? "disabled" : ""%>
						value="<%=MarksheetListCtl.OP_PREVIOUS%>"></td>
					<th></th>
					<td align="right"><input type="submit" name="operation"
						<%=nextList.size() == 0 ? "disabled" : ""%>
						value="<%=MarksheetListCtl.OP_NEXT%>"></td>

				</tr>


			</table>

		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>