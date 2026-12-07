package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.CollegeBean;
import in.co.rays.proj4.bean.FacultyBean;
import in.co.rays.proj4.model.CollegeModel;
import in.co.rays.proj4.model.FacultyModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/FacultyCtl")
public class FacultyCtl extends BaseCtl<FacultyBean, FacultyModel> {

	@Override
	public void preload(HttpServletRequest request) {

		CollegeModel cmodel = new CollegeModel();

		List<CollegeBean> collegeList = cmodel.search(null, 0, 0);

		request.setAttribute("collegeList", collegeList);
	}

	@Override
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("collegeId"))) {
			pass = false;
			request.setAttribute("collegeId", "College is required");
		}

		if (DataValidator.isNull(request.getParameter("firstName"))) {
			pass = false;
			request.setAttribute("firstName", "First Name is required");
		}

		if (DataValidator.isNull(request.getParameter("lastName"))) {
			pass = false;
			request.setAttribute("lastName", "Last Name is required");
		}

		if (DataValidator.isNull(request.getParameter("email"))) {
			pass = false;
			request.setAttribute("email", "Email is required");
		}

		if (DataValidator.isNull(request.getParameter("mobileNo"))) {
			pass = false;
			request.setAttribute("mobileNo", "Mobile No is required");
		}

		if (DataValidator.isNull(request.getParameter("address"))) {
			pass = false;
			request.setAttribute("address", "Address is required");
		}

		if (DataValidator.isNull(request.getParameter("gender"))) {
			pass = false;
			request.setAttribute("gender", "Gender is required");
		}

		if (DataValidator.isNull(request.getParameter("dob"))) {
			pass = false;
			request.setAttribute("dob", "DOB is required");
		}

		return pass;
	}

	@Override
	public FacultyBean populateBean(HttpServletRequest request) {

		FacultyBean bean = new FacultyBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));

		bean.setCollegeId(DataUtility.getLong(request.getParameter("collegeId")));

		bean.setFirstName(DataUtility.getString(request.getParameter("firstName")));

		bean.setLastName(DataUtility.getString(request.getParameter("lastName")));

		bean.setEmail(DataUtility.getString(request.getParameter("email")));

		bean.setMobileNo(DataUtility.getString(request.getParameter("mobileNo")));

		bean.setAddress(DataUtility.getString(request.getParameter("address")));

		bean.setGender(DataUtility.getString(request.getParameter("gender")));

		bean.setDob(DataUtility.getDate(request.getParameter("dob")));

		return bean;
	}

	@Override
	protected String getView() {
		return ORSView.FACULTY_VIEW;
	}

	@Override
	protected FacultyModel getModel() {
		return new FacultyModel();
	}

}
