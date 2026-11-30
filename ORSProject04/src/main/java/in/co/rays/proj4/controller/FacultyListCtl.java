
package in.co.rays.proj4.controller;

import java.sql.Date;

import in.co.rays.proj4.bean.FacultyBean;
import in.co.rays.proj4.model.FacultyModel;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/FacultyListCtl")
public class FacultyListCtl extends BaseListCtl<FacultyBean, FacultyModel> {

	@Override
	public FacultyBean populateBean(HttpServletRequest request) {

		FacultyBean bean = new FacultyBean();

		String collegeId = request.getParameter("collegeId");

		if (collegeId != null && !collegeId.trim().isEmpty()) {
			bean.setCollegeId(Long.parseLong(collegeId));
		}

		bean.setFirstName(request.getParameter("firstName"));
		bean.setLastName(request.getParameter("lastName"));
		bean.setEmail(request.getParameter("email"));
		bean.setMobileNo(request.getParameter("mobileNo"));
		bean.setAddress(request.getParameter("address"));
		bean.setGender(request.getParameter("gender"));

		String dob = request.getParameter("dob");

		if (dob != null && !dob.trim().isEmpty()) {
			bean.setDob(Date.valueOf(dob));
		}

		return bean;
	}

	@Override
	protected String getView() {
		return ORSView.FACULTY_LIST_VIEW;
	}

	@Override
	protected FacultyModel getModel() {
		return new FacultyModel();
	}
}
