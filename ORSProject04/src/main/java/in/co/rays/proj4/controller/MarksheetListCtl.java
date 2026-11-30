package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.MarksheetBean;
import in.co.rays.proj4.model.MarksheetModel;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/MarksheetListCtl")
public class MarksheetListCtl extends BaseListCtl<MarksheetBean, MarksheetModel> {

    @Override
    public MarksheetBean populateBean(HttpServletRequest request) {

        MarksheetBean bean = new MarksheetBean();

        bean.setRollNo(request.getParameter("rollNo"));
        bean.setName(request.getParameter("name"));

        String studentId = request.getParameter("studentId");

        if (studentId != null && !studentId.trim().isEmpty()) {
            bean.setStudentId(Long.parseLong(studentId));
        }

        String physics = request.getParameter("physics");

        if (physics != null && !physics.trim().isEmpty()) {
            bean.setPhysics(Integer.parseInt(physics));
        }

        String chemistry = request.getParameter("chemistry");

        if (chemistry != null && !chemistry.trim().isEmpty()) {
            bean.setChemistry(Integer.parseInt(chemistry));
        }

        String maths = request.getParameter("maths");

        if (maths != null && !maths.trim().isEmpty()) {
            bean.setMaths(Integer.parseInt(maths));
        }

        return bean;
    }

    @Override
    protected String getView() {
        return ORSView.MARKSHEET_LIST_VIEW;
    }

    @Override
    protected MarksheetModel getModel() {
        return new MarksheetModel();
    }
}
