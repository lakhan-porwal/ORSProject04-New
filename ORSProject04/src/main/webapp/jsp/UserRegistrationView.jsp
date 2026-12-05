<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="java.util.HashMap"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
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
	HashMap<String, String> map = new HashMap<String, String>();
	map.put("Male", "Male");
	map.put("Female", "Female");
	map.put("Others", "Others");
	%>



	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1>User Registration</h1>

		<h3 style="color: red">
			<%=ServletUtility.getErrorMessage(request)%>
		</h3>

		<h3 style="color: green">
			<%=ServletUtility.getSuccessMessage(request)%>
		</h3>

		<form action="<%=ORSView.USER_REGISTRATION_CTL%>" method="post">

			<table>

				<tr>
					<th>First Name <span style="color: red">*</span></th>
					<td><input type="text" name="firstName"
						placeholder="Enter first name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("firstName", request)%>
					</td>
				</tr>

				<tr>
					<th>Last Name <span style="color: red">*</span></th>
					<td><input type="text" name="lastName"
						placeholder="Enter last name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lastName", request)%>
					</td>
				</tr>

				<tr>
					<th>Login <span style="color: red">*</span></th>
					<td><input type="text" name="login" placeholder="Enter login">
					</td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("login", request)%>
					</td>
				</tr>

				<tr>
					<th>Password <span style="color: red">*</span></th>
					<td><input type="password" name="password"
						placeholder="Enter password"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("password", request)%>
					</td>
				</tr>

				<tr>
					<th>Confirm Password <span style="color: red">*</span></th>
					<td><input type="password" name="confirmPassword"
						placeholder="Confirm password"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("confirmPassword", request)%>
					</td>
				</tr>

				<tr>
					<th>Date of Birth <span style="color: red">*</span></th>
					<td><input type="date" name="dob"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("dob", request)%>
					</td>
				</tr>

				<tr>
					<th>Mobile Number <span style="color: red">*</span></th>
					<td><input type="text" name="mobileNo"
						placeholder="Enter mobile number"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("mobileNo", request)%>
					</td>
				</tr>

				<tr>
					<th>Gender <span style="color: red">*</span></th>
					<td><%=HTMLUtility.getList("gender", "", map)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("gender", request)%>
					</td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=UserRegistrationCtl.OP_SIGN_UP%>"></td>
				</tr>

			</table>

		</form>

	</div>


</body>
</html>