<!DOCTYPE html>
<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="in.co.rays.proj4.bean.CollegeBean"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	List<CollegeBean> collegeList = (List<CollegeBean>) request.getAttribute("collegeList");
	%>

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.StudentBean"
		scope="request"></jsp:useBean>


	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1><%=bean.getId() > 0 ? "Update Student" : "Add Student"%></h1>
		<h3 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h3>
		<h3 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h3>


		<form action="<%=ORSView.STUDENT_CTL%>" method="post">
			<input type="hidden" name="id" value="<%=bean.getId()%>">

			<table>

				<tr>
					<th>FirstName<span style="color: red">*</span></th>
					<td><input type="text" name="firstName"
						value="<%=DataUtility.getStringData(bean.getFirstName())%>"
						placeholder="enter student firstName"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("firstName", request)%></td>
				</tr>

				<tr>
					<th>LastName<span style="color: red">*</span></th>
					<td><input type="text" name="lastName"
						value="<%=DataUtility.getStringData(bean.getLastName())%>"
						placeholder="enter student lastName"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lastName", request)%></td>
				</tr>

				<tr>
					<th>DOB<span style="color: red">*</span></th>
					<td><input type="date" name="dob"
						value="<%=DataUtility.getDateString(bean.getDob())%>"
						placeholder="enter student dob"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("dob", request)%></td>
				</tr>

				<tr>
					<th>MobileNo<span style="color: red">*</span></th>
					<td><input type="number" name="mobileNo"
						value="<%=DataUtility.getStringData(bean.getMobileNo())%>"
						placeholder="enter student mobileNo"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("mobileNo", request)%></td>
				</tr>

				<tr>
					<th>Email<span style="color: red">*</span></th>
					<td><input type="email" name="email"
						value="<%=DataUtility.getStringData(bean.getEmail())%>"
						placeholder="enter student email"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("email", request)%></td>
				</tr>

				<tr>
					<th>CollegeId</th>
					<td><%=HTMLUtility.getList("collegeId", DataUtility.getStringData(bean.getCollegeId()), collegeList)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("collegeId", request)%>
					</td>
				</tr>
				<tr>
					<th>CollegeName<span style="color: red">*</span></th>
					<td><%=HTMLUtility.getList("collegeName", DataUtility.getStringData(bean.getCollegeName()), collegeList)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("collegeName", request)%></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=StudentCtl.OP_SAVE%>"></td>
				</tr>


			</table>

		</form>

	</div>


</body>
</html>