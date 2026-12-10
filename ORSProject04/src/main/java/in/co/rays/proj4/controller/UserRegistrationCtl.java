package in.co.rays.proj4.controller;

import java.io.IOException;

import in.co.rays.proj4.bean.RoleBean;
import in.co.rays.proj4.bean.UserBean;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.model.UserModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import in.co.rays.proj4.util.ServletUtility;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UserRegistrationCtl")
public class UserRegistrationCtl extends BaseCtl<UserBean, UserModel> {

	public static final String OP_SIGN_UP = "SignUp";

	@Override
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("firstName"))) {
			pass = false;
			request.setAttribute("firstName", "First Name is required");
		}

		if (DataValidator.isNull(request.getParameter("lastName"))) {
			pass = false;
			request.setAttribute("lastName", "Last Name is required");
		}

		if (DataValidator.isNull(request.getParameter("login"))) {
			pass = false;
			request.setAttribute("login", "Login is required");
		}

		if (DataValidator.isNull(request.getParameter("password"))) {
			pass = false;
			request.setAttribute("password", "Password is required");
		}

		if (DataValidator.isNull(request.getParameter("confirmPassword"))) {
			pass = false;
			request.setAttribute("confirmPassword", "Confirm Password is required");
		}

		if (DataValidator.isNull(request.getParameter("dob"))) {
			pass = false;
			request.setAttribute("dob", "Date of Birth is required");
		}

		if (DataValidator.isNull(request.getParameter("mobileNo"))) {
			pass = false;
			request.setAttribute("mobileNo", "Mobile Number is required");
		}

		if (DataValidator.isNull(request.getParameter("gender"))) {
			pass = false;
			request.setAttribute("gender", "Gender is required");
		}

		return pass;
	}

	@Override
	public UserBean populateBean(HttpServletRequest request) {

		UserBean bean = new UserBean();

		bean.setFirstName(request.getParameter("firstName"));
		bean.setLastName(request.getParameter("lastName"));
		bean.setLogin(request.getParameter("login"));
		bean.setPassword(request.getParameter("password"));
		bean.setConfirmPassword(request.getParameter("confirmPassword"));
		bean.setDob(DataUtility.getDate(request.getParameter("dob")));
		bean.setMobileNo(request.getParameter("mobileNo"));
		bean.setGender(request.getParameter("gender"));

		bean.setRoleId(RoleBean.STUDENT);

		System.out.println("Role ID = " + bean.getRoleId());

		return bean;
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserModel model = getModel();
		UserBean bean = populateBean(request);

		try {

			model.add(bean);
			ServletUtility.setSuccessMessage("user registered successfully", request);

		} catch (DuplicateRecordException e) {
			ServletUtility.setErrorMessage("record already exist", request);
		}

		ServletUtility.forward(getView(), request, response);

	}

	@Override
	protected String getView() {
		return ORSView.USER_REGISTRATION_VIEW;
	}

	@Override
	protected UserModel getModel() {
		return new UserModel();
	}

}
