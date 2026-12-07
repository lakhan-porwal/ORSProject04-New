package in.co.rays.proj4.controller;

import java.sql.Date;
import java.util.List;

import in.co.rays.proj4.bean.CollegeBean;
import in.co.rays.proj4.bean.StudentBean;
import in.co.rays.proj4.model.CollegeModel;
import in.co.rays.proj4.model.StudentModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/StudentCtl")
public class StudentCtl extends BaseCtl<StudentBean, StudentModel> {

	@Override
	public void preload(HttpServletRequest request) {

		CollegeModel cmodel = new CollegeModel();

		List<CollegeBean> collegeList = cmodel.search(null, 0, 0);

		request.setAttribute("collegeList", collegeList);

	}

	@Override
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("firstName"))) {
			pass = false;
			request.setAttribute("firstName", "firstName is required");
		}

		if (DataValidator.isNull(request.getParameter("lastName"))) {
			pass = false;
			request.setAttribute("lastName", "lastName is required");
		}

		if (DataValidator.isNull(request.getParameter("dob"))) {
			pass = false;
			request.setAttribute("dob", "dob is required");
		}

		if (DataValidator.isNull(request.getParameter("mobileNo"))) {
			pass = false;
			request.setAttribute("mobileNo", "mobileNo is required");
		}

		if (DataValidator.isNull(request.getParameter("email"))) {
			pass = false;
			request.setAttribute("email", "email is required");
		}

		if (DataValidator.isNull(request.getParameter("collegeId"))) {
			pass = false;
			request.setAttribute("collegeId", "collegeId is required");
		}

		return pass;
	}

	@Override
	public StudentBean populateBean(HttpServletRequest request) {

		StudentBean bean = new StudentBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));

		bean.setFirstName(DataUtility.getString(request.getParameter("firstName")));

		bean.setLastName(DataUtility.getString(request.getParameter("lastName")));

		bean.setDob(DataUtility.getDate(request.getParameter("dob")));

		bean.setMobileNo(DataUtility.getString(request.getParameter("mobileNo")));

		bean.setEmail(DataUtility.getString(request.getParameter("email")));

		bean.setCollegeId(DataUtility.getLong(request.getParameter("collegeId")));

		bean.setCollegeName(DataUtility.getString(request.getParameter("collegeName")));

		return bean;
	}

	@Override
	protected String getView() {
		return ORSView.STUDENT_VIEW;
	}

	@Override
	protected StudentModel getModel() {
		return new StudentModel();
	}

}
