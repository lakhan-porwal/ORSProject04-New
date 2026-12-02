<%@page import="in.co.rays.proj4.bean.UserBean"%>
<%@ page import="in.co.rays.proj4.controller.*"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ORS Project</title>
</head>

<body>

	<%
	UserBean userbean = (UserBean) session.getAttribute("user");
	String roleName = (String) session.getAttribute("role");
	boolean isLogin = userbean != null;
	String welcomeMsg = "Hi, ";
	%>

	<%
	if (isLogin) {
	%>

	<h2><%=welcomeMsg + userbean.getFirstName() + "(" + roleName + ")"%></h2>

	<a href="<%=ORSView.LOGIN_CTL + "?operation=logout"%>">Logout</a>


	<!-- Role -->
	<a href="<%=ORSView.ROLE_CTL%>">Add Role</a> |
	<a href="<%=ORSView.ROLE_LIST_CTL%>">Role List</a> |

	<!-- College -->
	<a href="<%=ORSView.COLLEGE_CTL%>">Add College</a> |
	<a href="<%=ORSView.COLLEGE_LIST_CTL%>">College List</a> |

	<!-- Course -->
	<a href="<%=ORSView.COURSE_CTL%>">Add Course</a> |
	<a href="<%=ORSView.COURSE_LIST_CTL%>">Course List</a> |

	<!-- Faculty -->
	<a href="<%=ORSView.FACULTY_CTL%>">Add Faculty</a> |
	<a href="<%=ORSView.FACULTY_LIST_CTL%>">Faculty List</a> |

	<!-- Marksheet -->
	<a href="<%=ORSView.MARKSHEET_CTL%>">Add Marksheet</a> |
	<a href="<%=ORSView.MARKSHEET_LIST_CTL%>">Marksheet List</a> |

	<!-- Student -->
	<a href="<%=ORSView.STUDENT_CTL%>">Add Student</a> |
	<a href="<%=ORSView.STUDENT_LIST_CTL%>">Student List</a> |

	<!-- Subject -->
	<a href="<%=ORSView.SUBJECT_CTL%>">Add Subject</a> |
	<a href="<%=ORSView.SUBJECT_LIST_CTL%>">Subject List</a> |

	<!-- User -->
	<a href="<%=ORSView.USER_CTL%>">Add User</a> |
	<a href="<%=ORSView.USER_LIST_CTL%>">User List</a> |

	<%
	} else {
	%>

	<h2>Hii, Guest</h2>

	<a href="<%=ORSView.LOGIN_CTL%>">Login</a> |
	<a href="<%=ORSView.USER_REGISTRATION_CTL%>">SignUp</a> |
	<%
	}
	%>

	<a href="<%=ORSView.WELCOME_CTL%>">Welcome</a>
	<hr>

</body>
</html>
