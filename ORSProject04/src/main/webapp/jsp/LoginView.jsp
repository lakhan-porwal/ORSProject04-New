<%@page import="in.co.rays.proj4.util.MessageSource"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>
<%@page import="in.co.rays.proj4.controller.LoginCtl"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>Login</title>
</head>

<body>

	<%
	String succ = ServletUtility.getSuccessMessage(request);
	String error = ServletUtility.getErrorMessage(request);
	%>

	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1><%=ms.get("login.title")%></h1>

		<h3 style="color: green">
			<%=succ%>
		</h3>

		<h3 style="color: red">
			<%=error%>
		</h3>

		<form action="<%=ORSView.LOGIN_CTL%>" method="post">

			<table>

				<tr>
					<th><%=ms.get("login.email")%></th>

					<td><input type="text" name="login"
						placeholder="<%=ms.get("login.email")%>" value=""></td>

					<td style="color: red"><%=ServletUtility.getErrorMessage("login", request)%>
					</td>
				</tr>

				<tr>
					<th><%=ms.get("login.password")%></th>

					<td><input type="password" name="password"
						placeholder="<%=ms.get("login.password")%>" value=""></td>

					<td style="color: red"><%=ServletUtility.getErrorMessage("password", request)%>
					</td>
				</tr>

				<tr>
					<th></th>
					<td>
						<button type="submit" name="operation"
							value="<%=LoginCtl.OP_SIGN_IN%>">
							<%=ms.get("login.signin")%>
						</button>
					</td>
				</tr>

			</table>

		</form>

	</div>

</body>
</html>
