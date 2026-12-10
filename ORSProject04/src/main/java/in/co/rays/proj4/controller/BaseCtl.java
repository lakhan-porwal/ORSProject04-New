package in.co.rays.proj4.controller;

import java.io.IOException;

import in.co.rays.proj4.bean.BaseBean;
import in.co.rays.proj4.bean.UserBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.model.BaseModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import in.co.rays.proj4.util.MessageSource;
import in.co.rays.proj4.util.ServletUtility;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public abstract class BaseCtl<B extends BaseBean, M extends BaseModel> extends HttpServlet {

	public static final String OP_SAVE = "Save";
	public static final String OP_UPDATE = "Update";
	public static final String OP_CANCEL = "Cancel";
	public static final String OP_DELETE = "Delete";
	public static final String OP_LIST = "List";
	public static final String OP_SEARCH = "Search";
	public static final String OP_VIEW = "View";
	public static final String OP_NEXT = "Next";
	public static final String OP_PREVIOUS = "Previous";
	public static final String OP_NEW = "New";
	public static final String OP_GO = "Go";
	public static final String OP_BACK = "Back";
	public static final String OP_LOG_OUT = "Logout";

	public static final String HAS_ERROR = "haserror";
	public static final String MESSAGE = "message";

	public static final String MSG_SUCCESS = "success";
	public static final String MSG_ERROR = "error";

	// This method use for check input data enter by user.
	public boolean validate(HttpServletRequest request) {
		return true;
	}

	// This method use for get data from view by using
	// request.getParameter("ParameterName") and set into bean
	public B populateBean(HttpServletRequest request) {
		return null;

	}

	// Data loaded at them time of HTML page loaded like dropdownList
	public void preload(HttpServletRequest request) {

	}

	protected BaseBean populateDTO(BaseBean dto, HttpServletRequest request) {

		String createdBy = request.getParameter("createdBy");
		String modifiedBy = null;
		UserBean userbean = (UserBean) request.getSession().getAttribute("user");

		if (userbean == null) {
			createdBy = "root";
			modifiedBy = "root";

		} else {
			modifiedBy = userbean.getLogin();
			// If record is createdBy First time
			if ("null".equalsIgnoreCase(createdBy) || DataValidator.isNull(createdBy)) {
				createdBy = modifiedBy;
			}
		}
		dto.setCreatedBy(createdBy);
		dto.setModifiedBy(modifiedBy);
		long cdt = DataUtility.getLong(request.getParameter("createdDatetime"));
		if (cdt > 0) {
			dto.setCreatedDateTime(DataUtility.getTimestamp(cdt));
		} else {
			dto.setCreatedDateTime(DataUtility.getCurrentTimestamp());
		}
		dto.setModifiedDateTime(DataUtility.getCurrentTimestamp());
		return dto;
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		long id = DataUtility.getLong(request.getParameter("id"));
		M model = getModel();

		if (id > 0) {
			BaseBean bean = model.findByPK(id);
			ServletUtility.setBean(bean, request);
		}

		ServletUtility.forward(getView(), request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		M model = getModel();
		B bean = populateBean(request);

		// Preserve bean data in request
		ServletUtility.setBean(bean, request);

		try {

			// Check whether record is new or existing
			if (bean.getId() > 0) {

				model.update(bean);

				ServletUtility.setSuccessMessage("Record updated Successfully", request);

			} else {

				model.add(bean);

				ServletUtility.setSuccessMessage("Record saved Successfully", request);
			}

		} catch (DuplicateRecordException e) {

			ServletUtility.setErrorMessage("Record already exist", request);

		} catch (ApplicationException e) {

			e.printStackTrace();

			ServletUtility.setErrorMessage(e.getMessage(), request);
		}

		ServletUtility.forward(getView(), request, response);
	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		preload(request);

		MessageSource messagesource = MessageSource.getInstance();

		if (request.getMethod().equalsIgnoreCase("POST")) {
			if (validate(request) == false) {
				ServletUtility.forward(getView(), request, response);
				return;
			}

		}

		super.service(request, response);
	}

	protected abstract String getView();

	protected abstract M getModel();
}
