package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.MarksheetBean;
import in.co.rays.proj4.bean.StudentBean;
import in.co.rays.proj4.model.MarksheetModel;
import in.co.rays.proj4.model.StudentModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/MarksheetCtl")
public class MarksheetCtl extends BaseCtl<MarksheetBean, MarksheetModel> {

	@Override
	public void preload(HttpServletRequest request) {

		StudentModel smodel = new StudentModel();

		List<StudentBean> studentList = smodel.search(null, 0, 0);

		request.setAttribute("studentList", studentList);

	}

	@Override
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("rollNo"))) {
			pass = false;
			request.setAttribute("rollNo", "rollNo is required");
		}
		if (DataValidator.isNull(request.getParameter("studentId"))) {
			pass = false;
			request.setAttribute("studentId", "studentId is required");
		}
		if (DataValidator.isNull(request.getParameter("name"))) {
			pass = false;
			request.setAttribute("name", "name is required");
		}
		if (DataValidator.isNull(request.getParameter("physics"))) {
			pass = false;
			request.setAttribute("physics", "physics is required");
		}
		if (DataValidator.isNull(request.getParameter("chemistry"))) {
			pass = false;
			request.setAttribute("chemistry", "chemistry is required");
		}
		if (DataValidator.isNull(request.getParameter("maths"))) {
			pass = false;
			request.setAttribute("maths", "maths is required");
		}

		return pass;
	}

	@Override
	public MarksheetBean populateBean(HttpServletRequest request) {

		MarksheetBean bean = new MarksheetBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));

		bean.setRollNo(DataUtility.getString(request.getParameter("rollNo")));

		bean.setStudentId(DataUtility.getLong(request.getParameter("studentId")));

		bean.setName(DataUtility.getString(request.getParameter("name")));

		bean.setPhysics(DataUtility.getInt(request.getParameter("physics")));

		bean.setChemistry(DataUtility.getInt(request.getParameter("chemistry")));

		bean.setMaths(DataUtility.getInt(request.getParameter("maths")));

		return bean;
	}

	@Override
	protected String getView() {
		return ORSView.MARKSHEET_VIEW;
	}

	@Override
	protected MarksheetModel getModel() {
		return new MarksheetModel();
	}

}
