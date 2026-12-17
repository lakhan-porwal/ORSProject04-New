package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.MarksheetBean;
import in.co.rays.proj4.model.MarksheetModel;

import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/MarksheetReportCtl")
public class MarksheetReportCtl extends BaseReportCtl<MarksheetBean> {

	public List<MarksheetBean> getList() {
		MarksheetModel model = new MarksheetModel();
		@SuppressWarnings("unchecked")
		List<MarksheetBean> users = model.list();
		return users;
	}

	public String getView() {
		return ORSView.MARKSHEET_REPORT_VIEW;
	}

	public String getCompiledReportKey() {
		return "MARKSHEET_LIST_COMPILED_REPORT";
	}

}
