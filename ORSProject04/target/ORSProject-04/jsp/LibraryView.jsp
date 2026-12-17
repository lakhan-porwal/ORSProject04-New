<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@page import="in.co.rays.proj4.controller.LibraryCtl"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Library</title>
</head>
<body>

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.LibraryBean"
		scope="request">
	</jsp:useBean>

	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1><%=bean.getId() > 0 ? "Update Library" : "Add Library"%></h1>

		<h3 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h3>

		<h3 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h3>

		<form action="<%=ORSView.LIBRARY_CTL%>" method="post">
			<input type="hidden" name="id" value="<%=bean.getId()%>">
			<table>

				<tr>
					<th>Library Name<span style="color: red">*</span></th>
					<td><input type="text" name="libraryName"
						value="<%=DataUtility.getStringData(bean.getLibraryName())%>"
						placeholder="Enter Library Name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("libraryName", request)%>
					</td>
				</tr>

				<tr>
					<th>Address<span style="color: red">*</span></th>
					<td><input type="text" name="address"
						value="<%=DataUtility.getStringData(bean.getAddress())%>"
						placeholder="Enter Library Address"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("address", request)%>
					</td>
				</tr>

				<tr>
					<th>Total Books<span style="color: red">*</span></th>
					<td><input type="number" name="totalBooks"
						value="<%=DataUtility.getStringData(bean.getTotalBooks())%>"
						placeholder="Enter Total Books"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("totalBooks", request)%>
					</td>
				</tr>

				<tr>
					<th>Contact No<span style="color: red">*</span></th>
					<td><input type="text" name="contactNo"
						value="<%=DataUtility.getStringData(bean.getContactNo())%>"
						placeholder="Enter Contact Number"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("contactNo", request)%>
					</td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=LibraryCtl.OP_SAVE%>"></td>
				</tr>

			</table>

		</form>

	</div>

</body>
</html>
