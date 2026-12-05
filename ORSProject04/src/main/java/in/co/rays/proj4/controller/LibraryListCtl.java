package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.LibraryBean;
import in.co.rays.proj4.model.LibraryModel;
import in.co.rays.proj4.util.DataUtility;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/LibraryListCtl")
public class LibraryListCtl extends BaseListCtl<LibraryBean, LibraryModel> {

	@Override
	public LibraryBean populateBean(HttpServletRequest request) {

		LibraryBean bean = new LibraryBean();

		bean.setLibraryName(DataUtility.getString(request.getParameter("libraryName")));

		bean.setAddress(DataUtility.getString(request.getParameter("address")));

		bean.setTotalBooks(DataUtility.getInt(request.getParameter("totalBooks")));

		bean.setContactNo(DataUtility.getString(request.getParameter("contactNo")));

		return bean;
	}

	@Override
	public String getView() {
		return ORSView.LIBRARY_LIST_VIEW;
	}

	@Override
	public LibraryModel getModel() {
		return new LibraryModel();
	}
}
