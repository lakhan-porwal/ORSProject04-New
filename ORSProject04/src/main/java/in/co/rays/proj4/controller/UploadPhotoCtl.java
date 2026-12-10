package in.co.rays.proj4.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

import in.co.rays.proj4.bean.UserBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.model.RoleModel;
import in.co.rays.proj4.model.UserModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import in.co.rays.proj4.util.PropertyReader;
import in.co.rays.proj4.util.ServletUtility;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/ctl/UploadPhotoCtl")
@MultipartConfig
public class UploadPhotoCtl extends HttpServlet {

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		long id = DataUtility.getLong(request.getParameter("id"));
		UserModel model = new UserModel();
		UserBean bean = model.findByPK(id);
		ServletUtility.setBean(bean, request);

		RoleModel rmodel = new RoleModel();
		try {
			List l = rmodel.list();
			request.setAttribute("roleList", l);
		} catch (ApplicationException e) {
		}

		super.service(request, response);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		long id = DataUtility.getLong(request.getParameter("id"));

		UserModel model = new UserModel();
		UserBean bean = null;

		try {
			bean = model.findByPK(id);
		} catch (Exception e) {
			e.printStackTrace();
		}

		String photoPath = PropertyReader.getValue("photoPath");

		System.out.println("user photo: " + bean.getPhoto());

		// User photo available
		if (bean != null && DataValidator.isNotNull(bean.getPhoto())) {

			File file = new File(photoPath, bean.getPhoto());

			if (file.exists()) {

				response.setContentType(getServletContext().getMimeType(file.getName()));

				InputStream in = new java.io.FileInputStream(file);
				OutputStream out = response.getOutputStream();

				int bytesRead = in.read();

				while (bytesRead != -1) {
					out.write(bytesRead);
					bytesRead = in.read();
				}

				in.close();
				out.close();

				return;
			}
		}

		// Default photo
		InputStream in = getServletContext().getResourceAsStream("/img/logo.png");

		response.setContentType("image/png");

		OutputStream out = response.getOutputStream();

		int bytes = in.read();

		while (bytes != -1) {
			out.write(bytes);
			bytes = in.read();
		}

		in.close();
		out.close();
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// Get uploaded photo
		Part part = request.getPart("photo");

		if (part == null || part.getSize() == 0) {
			ServletUtility.setErrorMessage("Photo is required", request);
			ServletUtility.forward(getView(), request, response);
			return;
		}

		String fileName = part.getSubmittedFileName();

		String photoPath = PropertyReader.getValue("photoPath");

		File folder = new File(photoPath);

		if (!folder.exists()) {
			folder.mkdirs();
		}

		File destFile = new File(folder, fileName);

		InputStream input = part.getInputStream();
		FileOutputStream output = new FileOutputStream(destFile);

		int bytesRead = input.read();

		while (bytesRead != -1) {
			output.write(bytesRead);
			bytesRead = input.read();
		}

		input.close();
		output.close();

		try {

			long id = DataUtility.getLong(request.getParameter("id"));

			UserModel model = new UserModel();

			model.updatePhoto(id, fileName);

			ServletUtility.setSuccessMessage("photo upload successfully", request);

		} catch (ApplicationException e) {
			e.printStackTrace();
			ServletUtility.setErrorMessage("Photo upload failed", request);
		}

		ServletUtility.forward(getView(), request, response);
	}

	public String getView() {
		return ORSView.USER_VIEW;
	}

}