<%@page import="in.co.rays.proj4.model.RoleModel"%>
<%@page import="in.co.rays.proj4.bean.RoleBean"%>
<%@page import="in.co.rays.proj4.util.MessageSource"%>
<%@page import="in.co.rays.proj4.bean.UserBean"%>
<%@page import="in.co.rays.proj4.controller.*"%>

<%
MessageSource ms = MessageSource.getInstance();

UserBean userBean = (UserBean) session.getAttribute("user");

String roleName = (String) session.getAttribute("role");

boolean isLogin = userBean != null;

String welcomeMsg = "Hi, ";

String locale = ms.getLanguage();

// Get Role Name if session role is null
if (isLogin && roleName == null) {
	try {
		RoleModel roleModel = new RoleModel();

		RoleBean roleBean = roleModel.findByPK(userBean.getRoleId());

		if (roleBean != null) {
	roleName = roleBean.getName();
	session.setAttribute("role", roleName);
		}

	} catch (Exception e) {
		e.printStackTrace();
	}
}
%>


<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>ORS Project</title>
</head>

<body>

	<table>
		<tr style="width: 100%;">

			<!-- Menu Links -->
			<td style="width: 98%;">
				<%
				if (isLogin) {
				%>

				<div>

					<h3>
						<b><%=welcomeMsg + userBean.getFirstName() + "(" + roleName + ")"%></b>
					</h3>

					<!-- Welcome -->
					<a href="<%=ORSView.WELCOME_CTL%>"><b>Welcome</b></a> |

					<!-- Role -->
					<a href="<%=ORSView.ROLE_CTL%>"><b>Add Role</b></a> | <a
						href="<%=ORSView.ROLE_LIST_CTL%>"><b>Role List</b></a> |

					<!-- College -->
					<a href="<%=ORSView.COLLEGE_CTL%>"><b>Add College</b></a> | <a
						href="<%=ORSView.COLLEGE_LIST_CTL%>"><b>College List</b></a> |

					<!-- Course -->
					<a href="<%=ORSView.COURSE_CTL%>"><b>Add Course</b></a> | <a
						href="<%=ORSView.COURSE_LIST_CTL%>"><b>Course List</b></a> |

					<!-- Subject -->
					<a href="<%=ORSView.SUBJECT_CTL%>"><b>Add Subject</b></a> | <a
						href="<%=ORSView.SUBJECT_LIST_CTL%>"><b>Subject List</b></a> |

					<!-- Faculty -->
					<a href="<%=ORSView.FACULTY_CTL%>"><b>Add Faculty</b></a> | <a
						href="<%=ORSView.FACULTY_LIST_CTL%>"><b>Faculty List</b></a> |

					<!-- Student -->
					<a href="<%=ORSView.STUDENT_CTL%>"><b>Add Student</b></a> | <a
						href="<%=ORSView.STUDENT_LIST_CTL%>"><b>Student List</b></a> |

					<!-- Marksheet -->
					<a href="<%=ORSView.MARKSHEET_CTL%>"><b>Add Marksheet</b></a> | <a
						href="<%=ORSView.MARKSHEET_LIST_CTL%>"><b>Marksheet List</b></a> |

					<!-- User -->
					<a href="<%=ORSView.USER_CTL%>"><b>Add User</b></a> | <a
						href="<%=ORSView.USER_LIST_CTL%>"><b>User List</b></a> |

					<!-- Library -->
					<a href="<%=ORSView.LIBRARY_CTL%>"><b>Add Library</b></a> | <a
						href="<%=ORSView.LIBRARY_LIST_CTL%>"><b>Library List</b></a> |

					<!-- Attendance -->
					<a href="<%=ORSView.ATTENDANCE_CTL%>"><b>Add Attendance</b></a> | <a
						href="<%=ORSView.ATTENDANCE_LIST_CTL%>"><b>Attendance List</b></a>
					|

					<!-- Logout -->
					<a href="<%=ORSView.LOGIN_CTL + "?operation=logout"%>"> <b>Logout</b>
					</a>

				</div> <%
 }

 if (!isLogin) {
 %>

				<div>

					<h3>Hi, Guest</h3>

					<a href="<%=ORSView.WELCOME_CTL%>"><b>Welcome</b></a> | <a
						href="<%=ORSView.LOGIN_CTL%>"><b>Login</b></a> | <a
						href="<%=ORSView.USER_REGISTRATION_CTL%>"> <b>SignUp</b>
					</a>

				</div> <%
 }
 %>

			</td>

			<!-- Language Dropdown -->
			<td style="width: 120px; text-align: center;">

				<form style="margin: 0;">

					<select name="lang" onchange="this.form.submit()">

						<option value="en" <%=("en".equals(locale)) ? "selected" : ""%>>
							English</option>

						<option value="hi" <%=("hi".equals(locale)) ? "selected" : ""%>>
							Hindi</option>

					</select>

				</form>

			</td>

			<!-- Application Logo -->
			<td style="width: 10%; text-align: right;"><img
				src="<%=request.getContextPath()%>/img/customLogo.jpg" width="100"
				height="40" alt="Rays Technologies"></td>

		</tr>
	</table>

	<hr>

	<%@ include file="Footer.jsp"%>

</body>
</html>