package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.LibraryBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

/**
 * Provides database operations for library records.
 *
 * @author Lakhan Porwal
 */
public class LibraryModel extends BaseModel<LibraryBean> {

	/**
	 * Inserts a library after checking that its name is unique.
	 *
	 * @param bean library data to insert
	 * @return the generated library ID
	 * @throws ApplicationException      if the database operation fails
	 * @throws DuplicateRecordException if a library with the same name exists
	 */
	@Override
	public long add(LibraryBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;
		long pk = 0;

		LibraryBean existBean = findByName(bean.getLibraryName());

		if (existBean != null) {
			throw new DuplicateRecordException("Library already exists");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			pk = nextPK();

			pstmt = conn.prepareStatement("INSERT INTO ST_LIBRARY " + "(ID, NAME, ADDRESS, TOTAL_BOOKS, CONTACT_NO, "
					+ "CREATED_BY, MODIFIED_BY, CREATED_DATETIME, MODIFIED_DATETIME) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");

			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getLibraryName());
			pstmt.setString(3, bean.getAddress());
			pstmt.setInt(4, bean.getTotalBooks());
			pstmt.setString(5, bean.getContactNo());
			pstmt.setString(6, bean.getCreatedBy());
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setTimestamp(8, bean.getCreatedDateTime());
			pstmt.setTimestamp(9, bean.getModifiedDateTime());

			pstmt.executeUpdate();

			conn.commit();

		} catch (Exception e) {

			try {
				if (conn != null) {
					conn.rollback();
				}
			} catch (SQLException ex) {
				throw new ApplicationException("Library add rollback exception: " + ex.getMessage());
			}

			throw new ApplicationException("Exception in adding Library: " + e.getMessage());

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
	 * Updates an existing library after checking that its name is unique.
	 *
	 * @param bean library data containing the ID and updated values
	 * @throws ApplicationException      if the database operation fails
	 * @throws DuplicateRecordException if another library already has this name
	 */
	@Override
	public void update(LibraryBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;

		LibraryBean existBean = findByName(bean.getLibraryName());

		if (existBean != null && existBean.getId() != bean.getId()) {
			throw new DuplicateRecordException("Library already exists");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			pstmt = conn.prepareStatement("UPDATE ST_LIBRARY SET NAME=?, ADDRESS=?, " + "TOTAL_BOOKS=?, CONTACT_NO=?, "
					+ "MODIFIED_BY=?, MODIFIED_DATETIME=? WHERE ID=?");

			pstmt.setString(1, bean.getLibraryName());
			pstmt.setString(2, bean.getAddress());
			pstmt.setInt(3, bean.getTotalBooks());
			pstmt.setString(4, bean.getContactNo());
			pstmt.setString(5, bean.getModifiedBy());
			pstmt.setTimestamp(6, bean.getModifiedDateTime());
			pstmt.setLong(7, bean.getId());

			pstmt.executeUpdate();

			conn.commit();

		} catch (Exception e) {

			try {
				if (conn != null) {
					conn.rollback();
				}
			} catch (SQLException ex) {
				throw new ApplicationException("Library update rollback exception: " + ex.getMessage());
			}

			throw new ApplicationException("Exception in updating Library: " + e.getMessage());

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
	 * Finds a library by its exact name.
	 *
	 * @param libraryName library name to search for
	 * @return the matching library, or {@code null} if none is found
	 * @throws ApplicationException if the database operation fails
	 */
	public LibraryBean findByName(String libraryName) throws ApplicationException {

		return findByUniqueColumn("NAME", libraryName);
	}

	/**
	 * Builds SQL conditions from the populated library fields.
	 *
	 * @param bean library fields to use as filters; may be {@code null}
	 * @return SQL conditions beginning with {@code AND}, or an empty string
	 */
	@Override
	public String getWhereClause(LibraryBean bean) {

		StringBuffer sql = new StringBuffer();

		if (bean != null) {

			if (bean.getId() > 0) {
				sql.append(" AND ID = " + bean.getId());
			}

			if (bean.getLibraryName() != null && bean.getLibraryName().length() > 0) {
				sql.append(" AND NAME LIKE '" + bean.getLibraryName() + "%'");
			}

			if (bean.getAddress() != null && bean.getAddress().length() > 0) {
				sql.append(" AND ADDRESS LIKE '" + bean.getAddress() + "%'");
			}

			if (bean.getTotalBooks() > 0) {
				sql.append(" AND TOTAL_BOOKS = " + bean.getTotalBooks());
			}

			if (bean.getContactNo() != null && bean.getContactNo().length() > 0) {
				sql.append(" AND CONTACT_NO LIKE '" + bean.getContactNo() + "%'");
			}
		}

		return sql.toString();
	}

	/**
	 * Returns the database table used for library records.
	 *
	 * @return the library table name
	 */
	@Override
	public String getTable() {
		return "ST_LIBRARY";
	}

	/**
	 * Creates an empty library bean.
	 *
	 * @return a new {@link LibraryBean}
	 */
	@Override
	public LibraryBean getBean() {
		return new LibraryBean();
	}
}
