<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="java.util.HashMap"%>
<%@page import="in.co.rays.proj4.bean.CollegeBean"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	List<CollegeBean> collegeList = (List<CollegeBean>) request.getAttribute("collegeList");

	HashMap<String, String> map = new HashMap<String, String>();
	map.put("Male", "Male");
	map.put("Female", "Female");
	map.put("Others", "Others");
	%>

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.FacultyBean"
		scope="request"></jsp:useBean>


	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1><%=bean.getId() > 0 ? "Update Faculty" : "Add Faculty"%></h1>
		<h3 style="color: red"><%=ServletUtility.getErrorMessage(request)%></h3>
		<h3 style="color: green"><%=ServletUtility.getSuccessMessage(request)%></h3>

		<form action="<%=ORSView.FACULTY_CTL%>" method="post">
			<input type="hidden" name="id" value="<%=bean.getId()%>">

			<table>

				<tr>
					<th>College Name<span style="color: red">*</span></th>
					<td><%=HTMLUtility.getList("collegeId", DataUtility.getStringData(bean.getCollegeId()), collegeList)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("collegeId", request)%>
					</td>
				</tr>

				<tr>

					<th>FirstName<span style="color: red">*</span></th>
					<td><input type="text" name="firstName"
						value="<%=DataUtility.getStringData(bean.getFirstName())%>"
						placeholder="enter Faculty firstName"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("firstName", request)%></td>

				</tr>

				<tr>

					<th>LastName<span style="color: red">*</span></th>
					<td><input type="text" name="lastName"
						value="<%=DataUtility.getStringData(bean.getLastName())%>"
						placeholder="enter Faculty lastName"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lastName", request)%></td>

				</tr>

				<tr>

					<th>Email<span style="color: red">*</span></th>
					<td><input type="email" name="email"
						value="<%=DataUtility.getStringData(bean.getEmail())%>"
						placeholder="enter Faculty email"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("email", request)%></td>

				</tr>

				<tr>

					<th>MobileNo<span style="color: red">*</span></th>
					<td><input type="text" name="mobileNo"
						value="<%=DataUtility.getStringData(bean.getMobileNo())%>"
						placeholder="enter Faculty mobileNo"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("mobileNo", request)%></td>

				</tr>

				<tr>

					<th>Address<span style="color: red">*</span></th>
					<td><input type="text" name="address"
						value="<%=DataUtility.getStringData(bean.getAddress())%>"
						placeholder="enter Faculty address"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("address", request)%></td>

				</tr>

				<tr>
					<th>Gender<span style="color: red">*</span></th>
					<td><%=HTMLUtility.getList("gender", DataUtility.getStringData(bean.getGender()), map)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("gender", request)%>
					</td>
				</tr>

				<tr>

					<th>DOB<span style="color: red">*</span></th>
					<td><input type="date" name="dob"
						value="<%=DataUtility.getStringData(bean.getDob())%>"
						placeholder="enter Faculty dob"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("dob", request)%></td>

				</tr>

				<tr>

					<th></th>
					<td><input type="submit" name="operation"
						value="<%=FacultyCtl.OP_SAVE%>"></td>

				</tr>

			</table>

		</form>

	</div>

</body>
</html>