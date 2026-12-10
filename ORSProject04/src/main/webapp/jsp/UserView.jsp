<%@page import="in.co.rays.proj4.util.HTMLUtility"%>
<%@page import="java.util.HashMap"%>
<%@page import="in.co.rays.proj4.bean.RoleBean"%>
<%@page import="java.util.List"%>
<%@page import="in.co.rays.proj4.util.DataUtility"%>
<%@page import="in.co.rays.proj4.util.ServletUtility"%>
<%@page import="in.co.rays.proj4.controller.UserCtl"%>
<%@page import="in.co.rays.proj4.controller.ORSView"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add User</title>
</head>

<body>

	<%
	List<RoleBean> roleList = (List<RoleBean>) request.getAttribute("roleList");

	HashMap<String, String> map = new HashMap<String, String>();
	map.put("Male", "Male");
	map.put("Female", "Female");
	map.put("Others", "Others");
	%>

	<jsp:useBean id="bean" class="in.co.rays.proj4.bean.UserBean"
		scope="request"></jsp:useBean>


	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1><%=bean.getId() > 0 ? "Update User" : "Add User"%></h1>
		<h3 style="color: red">
			<%=ServletUtility.getErrorMessage(request)%>
		</h3>

		<h3 style="color: green">
			<%=ServletUtility.getSuccessMessage(request)%>
		</h3>

		<%
		if (bean.getId() > 0) {
		%>
		<form action="<%=ORSView.UPLOAD_PHOTO_CTL%>" method="POST"
			enctype="multipart/form-data">

			<input type="hidden" name="id" value="<%=bean.getId()%>">

			<table>

				<tr>
					<th>Photo</th>
				</tr>

				<tr>
					<td align="center"><img
						src="<%=ORSView.UPLOAD_PHOTO_CTL%>?id=<%=bean.getId()%>"
						width="80" height="80"
						style="object-fit: cover; border-radius: 50%; border: 1px solid #ccc;">
					</td>
				</tr>

				<tr>
					<td align="center"><input type="file" name="photo"></td>
				</tr>

				<tr>
					<td align="center"><input type="submit" value="Upload Photo">
					</td>
				</tr>

			</table>

		</form>
		<%
		}
		%>

		<form action="<%=ORSView.USER_CTL%>" method="post">

			<input type="hidden" name="id" value="<%=bean.getId()%>">

			<table>

				<tr>
					<th>First Name <span style="color: red">*</span></th>
					<td><input type="text" name="firstName"
						value="<%=DataUtility.getStringData(bean.getFirstName())%>"
						placeholder="Enter first name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("firstName", request)%>
					</td>
				</tr>

				<tr>
					<th>Last Name <span style="color: red">*</span></th>
					<td><input type="text" name="lastName"
						value="<%=DataUtility.getStringData(bean.getLastName())%>"
						placeholder="Enter last name"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("lastName", request)%>
					</td>
				</tr>

				<tr>
					<th>Login <span style="color: red">*</span></th>
					<td><input type="text" name="login"
						value="<%=DataUtility.getStringData(bean.getLogin())%>"
						placeholder="Enter login"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("login", request)%>
					</td>
				</tr>

				<tr>
					<th>Password <span style="color: red">*</span></th>
					<td><input type="password" name="password"
						value="<%=DataUtility.getStringData(bean.getPassword())%>"
						placeholder="Enter password"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("password", request)%>
					</td>
				</tr>

				<tr>
					<th>Confirm Password <span style="color: red">*</span></th>
					<td><input type="password" name="confirmPassword"
						value="<%=DataUtility.getStringData(bean.getPassword())%>"
						placeholder="Confirm password"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("confirmPassword", request)%>
					</td>
				</tr>

				<tr>
					<th>Date of Birth <span style="color: red">*</span></th>
					<td><input type="date" name="dob"
						value="<%=DataUtility.getDateString(bean.getDob())%>"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("dob", request)%>
					</td>
				</tr>

				<tr>
					<th>Mobile Number <span style="color: red">*</span></th>
					<td><input type="text" name="mobileNo"
						value="<%=DataUtility.getStringData(bean.getMobileNo())%>"
						placeholder="Enter mobile number"></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("mobileNo", request)%>
					</td>
				</tr>

				<tr>
					<th>Role <span style="color: red">*</span></th>
					<td><%=HTMLUtility.getList("roleId", DataUtility.getStringData(bean.getRoleId()), roleList)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("roleId", request)%>
					</td>
				</tr>

				<tr>
					<th>Gender <span style="color: red">*</span></th>
					<td><%=HTMLUtility.getList("gender", DataUtility.getStringData(bean.getGender()), map)%></td>
					<td style="color: red"><%=ServletUtility.getErrorMessage("gender", request)%>
					</td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=UserCtl.OP_SAVE%>"></td>
				</tr>

			</table>

		</form>

	</div>

</body>
</html>
