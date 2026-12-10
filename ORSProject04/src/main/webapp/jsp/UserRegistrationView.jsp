<%@page import="in.co.rays.proj4.util.MessageSource"%>
<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="java.util.HashMap"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
<%@page import="in.co.rays.proj4.controller.UserRegistrationCtl"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>User Registration</title>
</head>

<body>

	<%@ include file="Header.jsp"%>

	<%
	HashMap<String, String> map = new HashMap<String, String>();

	map.put("Male", ms.get("register.male"));
	map.put("Female", ms.get("register.female"));
	map.put("Others", ms.get("register.others"));
	%>

	<div align="center">

		<h1><%=ms.get("register.title")%></h1>

		<h3 style="color: red">
			<%=ServletUtility.getErrorMessage(request)%>
		</h3>

		<h3 style="color: green">
			<%=ServletUtility.getSuccessMessage(request)%>
		</h3>

		<form action="<%=ORSView.USER_REGISTRATION_CTL%>" method="post">

			<table>

				<tr>
					<th><%=ms.get("register.first")%> <span style="color: red">*</span>
					</th>
					<td><input type="text" name="firstName"
						placeholder="<%=ms.get("register.first")%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("firstName", request)%>
					</td>
				</tr>

				<tr>
					<th><%=ms.get("register.last")%> <span style="color: red">*</span>
					</th>
					<td><input type="text" name="lastName"
						placeholder="<%=ms.get("register.last")%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lastName", request)%>
					</td>
				</tr>

				<tr>
					<th><%=ms.get("register.email")%> <span style="color: red">*</span>
					</th>
					<td><input type="text" name="login"
						placeholder="<%=ms.get("register.email")%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("login", request)%>
					</td>
				</tr>

				<tr>
					<th><%=ms.get("register.password")%> <span style="color: red">*</span>
					</th>
					<td><input type="password" name="password"
						placeholder="<%=ms.get("register.password")%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("password", request)%>
					</td>
				</tr>

				<tr>
					<th><%=ms.get("register.confirm")%> <span style="color: red">*</span>
					</th>
					<td><input type="password" name="confirmPassword"
						placeholder="<%=ms.get("register.confirm")%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("confirmPassword", request)%>
					</td>
				</tr>

				<tr>
					<th><%=ms.get("register.dob")%> <span style="color: red">*</span>
					</th>
					<td><input type="date" name="dob"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("dob", request)%>
					</td>
				</tr>

				<tr>
					<th><%=ms.get("register.number")%> <span style="color: red">*</span>
					</th>
					<td><input type="text" name="mobileNo"
						placeholder="<%=ms.get("register.number")%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("mobileNo", request)%>
					</td>
				</tr>

				<tr>
					<th><%=ms.get("register.gender")%> <span style="color: red">*</span>
					</th>
					<td><%=HTMLUtility.getList("gender", "", map)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("gender", request)%>
					</td>
				</tr>

				<tr>
					<th></th>
					<td><button type="submit" name="operation"
							value="<%=UserRegistrationCtl.OP_SIGN_UP%>">
							<%=ms.get("register.signup")%>
						</button></td>
				</tr>

			</table>

		</form>

	</div>

</body>
</html>
