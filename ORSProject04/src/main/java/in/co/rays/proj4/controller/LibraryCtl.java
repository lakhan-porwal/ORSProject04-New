
package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.LibraryBean;
import in.co.rays.proj4.model.LibraryModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet("/ctl/LibraryCtl")
public class LibraryCtl extends BaseCtl<LibraryBean, LibraryModel> {

	@Override
	public void preload(HttpServletRequest request) {

	}

	@Override
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("libraryName"))) {
			pass = false;
			request.setAttribute("libraryName", "Library Name is required");
		}

		if (DataValidator.isNull(request.getParameter("address"))) {
			pass = false;
			request.setAttribute("address", "Address is required");
		}

		if (DataValidator.isNull(request.getParameter("totalBooks"))) {
			pass = false;
			request.setAttribute("totalBooks", "Total Books is required");
		}

		if (DataValidator.isNull(request.getParameter("contactNo"))) {
			pass = false;
			request.setAttribute("contactNo", "Contact No is required");
		}

		return pass;
	}

	@Override
	public LibraryBean populateBean(HttpServletRequest request) {

		LibraryBean bean = new LibraryBean();

		bean.setId(DataUtility.getLong(request.getParameter("id")));
		
		bean.setLibraryName(DataUtility.getString(request.getParameter("libraryName")));

		bean.setAddress(DataUtility.getString(request.getParameter("address")));

		bean.setTotalBooks(DataUtility.getInt(request.getParameter("totalBooks")));

		bean.setContactNo(DataUtility.getString(request.getParameter("contactNo")));

		return bean;
	}

	@Override
	protected String getView() {
		return ORSView.LIBRARY_VIEW;
	}

	@Override
	protected LibraryModel getModel() {
		return new LibraryModel();
	}
}
