package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;

import in.co.rays.proj4.bean.UserBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.EmailBuilder;
import in.co.rays.proj4.util.EmailMessage;
import in.co.rays.proj4.util.EmailUtility;
import in.co.rays.proj4.util.JDBCDataSource;

/**
 * Provides database operations for user records, including authentication,
 * searching, registration, password management, and photo updates.
 *
 * @author Lakhan Porwal
 */
public class UserModel extends BaseModel<UserBean> {

	/**
	 * Inserts a user record after checking that its login is unique.
	 *
	 * @param bean user data to insert
	 * @return the generated user ID
	 * @throws ApplicationException     if the database operation fails
	 * @throws DuplicateRecordException if the login is already in use
	 */
	@Override
	public long add(UserBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;
		long pk = 0;

		UserBean existBean = findByLogin(bean.getLogin());

		if (existBean != null) {
			throw new DuplicateRecordException("Login Id already exists");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			pk = nextPK();

			pstmt = conn.prepareStatement("insert into st_user values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getFirstName());
			pstmt.setString(3, bean.getLastName());
			pstmt.setString(4, bean.getLogin());
			pstmt.setString(5, bean.getPassword());
			pstmt.setDate(6, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(7, bean.getMobileNo());
			pstmt.setLong(8, bean.getRoleId());
			pstmt.setInt(9, bean.getUnSuccessfullLogin());
			pstmt.setString(10, bean.getGender());
			pstmt.setTimestamp(11, bean.getLastLogin());
			pstmt.setString(12, bean.getLock());
			pstmt.setString(13, bean.getRegisteredIP());
			pstmt.setString(14, bean.getLastLoginIP());
			pstmt.setString(15, bean.getCreatedBy());
			pstmt.setString(16, bean.getModifiedBy());
			pstmt.setTimestamp(17, bean.getCreatedDateTime());
			pstmt.setTimestamp(18, bean.getModifiedDateTime());
			pstmt.setString(19, bean.getPhoto());

			pstmt.executeUpdate();
			conn.commit();

			bean.setId(pk);

		} catch (Exception e) {
			try {
				if (conn != null) {
					conn.rollback();
				}
			} catch (SQLException ex) {
				throw new ApplicationException("User add rollback exception: " + ex.getMessage());
			}

			throw new ApplicationException("Exception in adding User: " + e.getMessage());

		} finally {
			try {
				if (pstmt != null) {
					pstmt.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

			JDBCDataSource.closeConnection(conn);
		}

		return pk;
	}

	/**
	 * Updates an existing user record after checking that its login is unique.
	 *
	 * @param bean user data containing the ID and updated values
	 * @throws ApplicationException     if the database operation fails
	 * @throws DuplicateRecordException if another user already uses the login
	 */
	@Override
	public void update(UserBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;

		UserBean existBean = findByLogin(bean.getLogin());

		if (existBean != null && existBean.getId() != bean.getId()) {
			throw new DuplicateRecordException("Login Id already exists");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			String sql = "UPDATE ST_USER SET " + "FIRST_NAME=?, LAST_NAME=?, LOGIN=?, PASSWORD=?, DOB=?, "
					+ "MOBILE_NO=?, ROLE_ID=?, UNSUCCESSFUL_LOGIN=?, GENDER=?, "
					+ "LAST_LOGIN=?, USER_LOCK=?, REGISTERED_IP=?, LAST_LOGIN_IP=?, "
					+ "MODIFIED_BY=?, MODIFIED_DATETIME=? WHERE ID=?";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, bean.getFirstName());
			pstmt.setString(2, bean.getLastName());
			pstmt.setString(3, bean.getLogin());
			pstmt.setString(4, bean.getPassword());
			pstmt.setDate(5, new java.sql.Date(bean.getDob().getTime()));
			pstmt.setString(6, bean.getMobileNo());
			pstmt.setLong(7, bean.getRoleId());
			pstmt.setInt(8, bean.getUnSuccessfullLogin());
			pstmt.setString(9, bean.getGender());
			pstmt.setTimestamp(10, bean.getLastLogin());
			pstmt.setString(11, bean.getLock());
			pstmt.setString(12, bean.getRegisteredIP());
			pstmt.setString(13, bean.getLastLoginIP());
			pstmt.setString(14, bean.getModifiedBy());
			pstmt.setTimestamp(15, bean.getModifiedDateTime());
			pstmt.setLong(16, bean.getId());

			pstmt.executeUpdate();
			conn.commit();

		} catch (Exception e) {
			try {
				if (conn != null) {
					conn.rollback();
				}
			} catch (SQLException ex) {
				throw new ApplicationException("User update rollback exception: " + ex.getMessage());
			}

			throw new ApplicationException("Exception in updating User: " + e.getMessage());

		} finally {
			try {
				if (pstmt != null) {
					pstmt.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

			JDBCDataSource.closeConnection(conn);
		}
	}

	/**
	 * Finds a user by the exact login value.
	 *
	 * @param login login value to search for
	 * @return the matching user, or {@code null} if no user is found
	 * @throws ApplicationException if the database operation fails
	 */
	public UserBean findByLogin(String login) throws ApplicationException {
		return findByUniqueColumn("LOGIN", login);
	}

	/**
	 * Authenticates a user using the supplied login and password.
	 *
	 * @param login    login value to authenticate
	 * @param password password to verify
	 * @return the matching user if the credentials are valid; otherwise
	 *         {@code null}
	 * @throws ApplicationException if the database operation fails
	 */
	public UserBean authenticate(String login, String password) throws ApplicationException {

		UserBean bean = findByLogin(login);

		if (bean != null && bean.getPassword().equals(password)) {
			return bean;
		}

		return null;
	}

	/**
	 * Builds the SQL conditions used to filter users by the populated bean fields.
	 *
	 * @param bean user fields to use as filters; may be {@code null}
	 * @return SQL conditions beginning with {@code AND}, or an empty string
	 */
	@Override
	public String getWhereClause(UserBean bean) {

		StringBuffer sql = new StringBuffer();

		if (bean != null) {

			if (bean.getId() > 0) {
				sql.append(" AND ID = " + bean.getId());
			}

			if (bean.getFirstName() != null && bean.getFirstName().length() > 0) {
				sql.append(" AND FIRST_NAME LIKE '" + bean.getFirstName() + "%'");
			}

			if (bean.getLastName() != null && bean.getLastName().length() > 0) {
				sql.append(" AND LAST_NAME LIKE '" + bean.getLastName() + "%'");
			}

			if (bean.getLogin() != null && bean.getLogin().length() > 0) {
				sql.append(" AND LOGIN LIKE '" + bean.getLogin() + "%'");
			}

			if (bean.getMobileNo() != null && bean.getMobileNo().length() > 0) {
				sql.append(" AND MOBILE_NO LIKE '" + bean.getMobileNo() + "%'");
			}

			if (bean.getRoleId() > 0) {
				sql.append(" AND ROLE_ID = " + bean.getRoleId());
			}

			if (bean.getGender() != null && bean.getGender().length() > 0) {
				sql.append(" AND GENDER = '" + bean.getGender() + "'");
			}

			if (bean.getDob() != null) {
				sql.append(" AND DOB = '" + new java.sql.Date(bean.getDob().getTime()) + "'");
			}
		}

		return sql.toString();
	}

	/**
	 * Updates the photo value for the user with the specified ID.
	 *
	 * @param id    ID of the user to update
	 * @param photo photo value to store
	 * @throws ApplicationException if the database operation fails
	 */
	public void updatePhoto(long id, String photo) throws ApplicationException {
		Connection conn = null;

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false); // Begin transaction
			PreparedStatement pstmt = conn.prepareStatement("UPDATE st_user SET PHOTO = ? WHERE ID = ?");
			pstmt.setString(1, photo);
			pstmt.setLong(2, id);
			pstmt.executeUpdate();
			conn.commit(); // End transaction
			pstmt.close();
		} catch (Exception e) {
			try {
				conn.rollback();
			} catch (Exception ex) {
				throw new ApplicationException("Exception : updatePhoto rollback exception " + ex.getMessage());
			}
			throw new ApplicationException("Exception in updating User Photo");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	/**
	 * Registers a user and sends a registration email containing the account
	 * credentials.
	 *
	 * @param bean user data to register
	 * @return the generated user ID
	 */
	public long register(UserBean bean) {

		long i = add(bean);

		HashMap<String, String> map = new HashMap<String, String>();
		EmailMessage msg = new EmailMessage();

		map.put("login", bean.getLogin());
		map.put("password", bean.getPassword());

		msg.setTo(bean.getLogin());
		msg.setSubject("User Registration");
		msg.setMessage(EmailBuilder.getUserRegistrationMessage(map));
		msg.setMessageType(EmailMessage.HTML_MSG);

		EmailUtility.sendMail(msg);

		return i;

	}

	/**
	 * Sends a password reminder email for the account matching the supplied login.
	 *
	 * @param login login value of the account
	 * @return the matching user, or {@code null} if no account is found
	 */
	public UserBean forgetPassword(String login) {

		UserBean bean = findByLogin(login);

		if (bean == null) {
			return null;
		}

		HashMap<String, String> map = new HashMap<String, String>();
		EmailMessage msg = new EmailMessage();

		if (bean != null) {

			map.put("login", bean.getLogin());
			map.put("password", bean.getPassword());
			map.put("firstName", bean.getFirstName());
			map.put("lastName", bean.getLastName());

			msg.setTo(bean.getLogin());
			msg.setSubject("Forget Password");
			msg.setMessage(EmailBuilder.getForgetPasswordMessage(map));
			msg.setMessageType(EmailMessage.HTML_MSG);

			EmailUtility.sendMail(msg);
		}

		return bean;

	}

	/**
	 * Changes the account password when the supplied current password matches, then
	 * sends a password-change notification email.
	 *
	 * @param login       login value of the account
	 * @param oldPassword current password to verify
	 * @param newPassword password to set
	 * @return the updated user, or {@code null} if no account is found or the
	 *         current password does not match
	 */
	public UserBean changePassword(String login, String oldPassword, String newPassword) {

		UserBean bean = findByLogin(login);

		if (bean != null && bean.getPassword().equals(oldPassword)) {

			bean.setPassword(newPassword);

			update(bean);

			HashMap<String, String> map = new HashMap<String, String>();

			EmailMessage msg = new EmailMessage();

			map.put("login", bean.getLogin());
			map.put("password", bean.getPassword());
			map.put("firstName", bean.getFirstName());
			map.put("lastName", bean.getLastName());

			msg.setTo(bean.getLogin());
			msg.setSubject("Change Password");
			msg.setMessage(EmailBuilder.getChangePasswordMessage(map));
			msg.setMessageType(EmailMessage.HTML_MSG);

			EmailUtility.sendMail(msg);

			return bean;
		}

		return null;
	}

	/**
	 * Returns the database table used for user records.
	 *
	 * @return the user table name
	 */
	@Override
	public String getTable() {
		return "st_user";
	}

	/**
	 * Creates an empty user bean.
	 *
	 * @return a new {@link UserBean}
	 */
	@Override
	public UserBean getBean() {
		return new UserBean();
	}
}
