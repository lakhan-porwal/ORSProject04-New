<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="in.co.rays.proj4.bean.StudentBean"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


	<%
	List<StudentBean> studentList = (List<StudentBean>) request.getAttribute("studentList");
	%>
	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.MarksheetBean"
		scope="request"></jsp:useBean>

	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1><%=bean.getId() > 0 ? "Update Marksheet" : "Add Marksheet"%></h1>
		<h3 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h3>
		<h3 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h3>

		<form action="<%=ORSView.MARKSHEET_CTL%>" method="post">
			<input type="hidden" name="id" value="<%=bean.getId()%>">

			<table>

				<th>RollNo<span style="color: red">*</span></th>
				<td><input type="number" name="rollNo"
					value="<%=DataUtility.getString(bean.getRollNo())%>"
					placeholder="enter Marksheet RollNo"></td>
				<td style="color: red"><%=ServletUtility.getErrorMessage("rollNo", request)%></td>

				</tr>

				<tr>

					<th>StudentId<span style="color: red">*</span></th>
					<td><%=HTMLUtility.getList("studentId", DataUtility.getStringData(bean.getStudentId()), studentList)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("studentId", request)%></td>

				</tr>

				<tr>

					<th>Name<span style="color: red">*</span></th>
					<td><input type="text" name="name"
						value="<%=DataUtility.getStringData(bean.getName())%>"
						placeholder="enter Marksheet name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("name", request)%></td>

				</tr>

				<tr>

					<th>Physics<span style="color: red">*</span></th>
					<td><input type="number" name="physics"
						value="<%=DataUtility.getStringData(bean.getPhysics())%>"
						placeholder="enter physics marks"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("physics", request)%></td>

				</tr>

				<tr>

					<th>Chemistry<span style="color: red">*</span></th>
					<td><input type="number" name="chemistry"
						value="<%=DataUtility.getStringData(bean.getChemistry())%>"
						placeholder="enter chemistry marks"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("chemistry", request)%></td>

				</tr>

				<tr>

					<th>Maths<span style="color: red">*</span></th>
					<td><input type="number" name="maths"
						value="<%=DataUtility.getStringData(bean.getMaths())%>"
						placeholder="enter Maths marks"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("maths", request)%></td>

				</tr>

				<tr>

					<th></th>
					<td><input type="submit" name="operation"
						value="<%=MarksheetCtl.OP_SAVE%>"></td>

				</tr>

			</table>

		</form>

	</div>

</body>
</html>