package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.CourseBean;
import in.co.rays.proj4.bean.SubjectBean;
import in.co.rays.proj4.model.CourseModel;
import in.co.rays.proj4.model.SubjectModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/SubjectCtl")
public class SubjectCtl extends BaseCtl<SubjectBean, SubjectModel> {

	@Override
	public void preload(HttpServletRequest request) {

		CourseModel cmodel = new CourseModel();

		List<CourseBean> courseList = cmodel.search(null, 0, 0);

		request.setAttribute("courseList", courseList);

	}

	@Override
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("name"))) {
			pass = false;
			request.setAttribute("name", "name is required");
		}

		if (DataValidator.isNull(request.getParameter("description"))) {
			pass = false;
			request.setAttribute("description", "description is required");
		}

		if (DataValidator.isNull(request.getParameter("courseId"))) {
			pass = false;
			request.setAttribute("courseId", "courseId is required");
		}

		return pass;
	}

	@Override
	public SubjectBean populateBean(HttpServletRequest request) {

		SubjectBean bean = new SubjectBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));

		bean.setName(DataUtility.getString(request.getParameter("name")));

		bean.setDescription(DataUtility.getString(request.getParameter("description")));

		bean.setCourseId(DataUtility.getLong(request.getParameter("courseId")));

		return bean;
	}

	@Override
	protected String getView() {
		return ORSView.SUBJECT_VIEW;
	}

	@Override
	protected SubjectModel getModel() {
		return new SubjectModel();
	}

}
