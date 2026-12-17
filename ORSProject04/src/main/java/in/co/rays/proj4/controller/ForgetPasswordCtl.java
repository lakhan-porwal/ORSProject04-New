package in.co.rays.proj4.controller;

import java.io.IOException;

import in.co.rays.proj4.bean.UserBean;
import in.co.rays.proj4.model.UserModel;
import in.co.rays.proj4.util.DataValidator;
import in.co.rays.proj4.util.ServletUtility;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ForgetPasswordCtl")
public class ForgetPasswordCtl extends BaseCtl<UserBean, UserModel> {

	@Override
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("login"))) {
			request.setAttribute("login", "login is required");
			pass = false;
		} else if (!DataValidator.isEmail(request.getParameter("login"))) {
			request.setAttribute("login", "login is required");
			pass = false;
		}

		return pass;

	}

	@Override
	public UserBean populateBean(HttpServletRequest request) {
		UserBean bean = new UserBean();

		bean.setLogin(request.getParameter("login"));

		return bean;
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserModel model = getModel();
		UserBean bean = populateBean(request);

		bean = model.forgetPassword(bean.getLogin());

		if (bean != null) {
			System.out.println("bean: " + bean.getFirstName());
			ServletUtility.setSuccessMessage("password has been sent to your registered email", request);
		} else {
			ServletUtility.setErrorMessage("invalid email password can't be send to this email", request);
		}

		ServletUtility.forward(getView(), request, response);

	}

	@Override
	public String getView() {
		return ORSView.FORGET_PASSWORD_VIEW;
	}

	@Override
	public UserModel getModel() {
		return new UserModel();
	}

}