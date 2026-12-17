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
						<%=welcomeMsg + userBean.getFirstName() + "(" + roleName + ")"%>
					</h3>

					<!-- Welcome -->
					<a href="<%=ORSView.WELCOME_CTL%>">Welcome</a> |

					<!-- Role -->
					<a href="<%=ORSView.ROLE_CTL%>">Add Role</a> | <a
						href="<%=ORSView.ROLE_LIST_CTL%>">Role List</a> |

					<!-- College -->
					<a href="<%=ORSView.COLLEGE_CTL%>">Add College</a> | <a
						href="<%=ORSView.COLLEGE_LIST_CTL%>">College List</a> |

					<!-- Course -->
					<a href="<%=ORSView.COURSE_CTL%>">Add Course</a> | <a
						href="<%=ORSView.COURSE_LIST_CTL%>">Course List</a> |

					<!-- Subject -->
					<a href="<%=ORSView.SUBJECT_CTL%>">Add Subject</a> | <a
						href="<%=ORSView.SUBJECT_LIST_CTL%>">Subject List</a> |

					<!-- Faculty -->
					<a href="<%=ORSView.FACULTY_CTL%>">Add Faculty</a> | <a
						href="<%=ORSView.FACULTY_LIST_CTL%>">Faculty List</a> |

					<!-- Student -->
					<a href="<%=ORSView.STUDENT_CTL%>">Add Student</a> | <a
						href="<%=ORSView.STUDENT_LIST_CTL%>">Student List</a> |

					<!-- Marksheet -->
					<a href="<%=ORSView.MARKSHEET_CTL%>">Add Marksheet</a> | <a
						href="<%=ORSView.MARKSHEET_LIST_CTL%>">Marksheet List</a> |

					<!-- User -->
					<a href="<%=ORSView.USER_CTL%>">Add User</a> | <a
						href="<%=ORSView.USER_LIST_CTL%>">User List</a> |

					<!-- Library -->
					<a href="<%=ORSView.LIBRARY_CTL%>">Add Library</a> | <a
						href="<%=ORSView.LIBRARY_LIST_CTL%>">Library List</a> |

					<!-- Attendance -->
					<a href="<%=ORSView.ATTENDANCE_CTL%>">Add Attendance</a> | <a
						href="<%=ORSView.ATTENDANCE_LIST_CTL%>">Attendance List</a> |

					<!-- Forget Password -->
					<a href="<%=ORSView.FORGET_PASSWORD_CTL%>">Forget Password</a> |

					<!-- Change Password -->
					<a href="<%=ORSView.CHANGE_PASSWORD_CTL%>">Change Password</a> |

					<!-- Logout -->
					<a href="<%=ORSView.LOGIN_CTL + "?operation=logout"%>">Logout</a>
				</div> <%
 }

 if (!isLogin) {
 %>

				<div>
					<h3>Hi, Guest</h3>

					<a href="<%=ORSView.WELCOME_CTL%>">Welcome</a> | <a
						href="<%=ORSView.LOGIN_CTL%>">Login</a> | <a
						href="<%=ORSView.USER_REGISTRATION_CTL%>">SignUp</a> | <a
						href="<%=ORSView.FORGET_PASSWORD_CTL%>">Forget Password</a>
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
