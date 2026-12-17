
package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import in.co.rays.proj4.bean.SubjectBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

/**
 * Provides database operations for subject records.
 *
 * @author Lakhan Porwal
 */
public class SubjectModel extends BaseModel<SubjectBean> {

	/**
	 * Inserts a subject after checking that its name is unique.
	 *
	 * @param bean subject data to insert
	 * @return the generated subject ID
	 * @throws ApplicationException      if the database operation fails
	 * @throws DuplicateRecordException if a subject with the same name exists
	 */
	@Override
	public long add(SubjectBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		long pk = nextPK();

		SubjectBean existBean = findByName(bean.getName());

		if (existBean != null) {
			throw new DuplicateRecordException("Subject already exists");
		}

		try {
			conn = JDBCDataSource.getConnection();

			pstmt = conn.prepareStatement(
					"INSERT INTO ST_SUBJECT (ID, NAME, DESCRIPTION, COURSE_ID, CREATED_BY, MODIFIED_BY, CREATED_DATETIME, MODIFIED_DATETIME) "
							+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)");

			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getName());
			pstmt.setString(3, bean.getDescription());
			pstmt.setLong(4, bean.getCourseId());
			pstmt.setString(5, bean.getCreatedBy());
			pstmt.setString(6, bean.getModifiedBy());
			pstmt.setTimestamp(7, bean.getCreatedDateTime());
			pstmt.setTimestamp(8, bean.getModifiedDateTime());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			throw new ApplicationException("Exception in adding Subject: " + e.getMessage());
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return pk;
	}

	/**
	 * Updates an existing subject after checking that its name is unique.
	 *
	 * @param bean subject data containing the ID and updated values
	 * @throws ApplicationException      if the database operation fails
	 * @throws DuplicateRecordException if another subject already has this name
	 */
	@Override
	public void update(SubjectBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;

		SubjectBean existBean = findByName(bean.getName());

		if (existBean != null && existBean.getId() != bean.getId()) {
			throw new DuplicateRecordException("Subject already exists");
		}

		try {
			conn = JDBCDataSource.getConnection();

			pstmt = conn.prepareStatement(
					"UPDATE ST_SUBJECT SET NAME=?, DESCRIPTION=?, COURSE_ID=?, MODIFIED_BY=?, MODIFIED_DATETIME=? WHERE ID=?");

			pstmt.setString(1, bean.getName());
			pstmt.setString(2, bean.getDescription());
			pstmt.setLong(3, bean.getCourseId());
			pstmt.setString(4, bean.getModifiedBy());
			pstmt.setTimestamp(5, bean.getModifiedDateTime());
			pstmt.setLong(6, bean.getId());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			throw new ApplicationException("Exception in updating Subject: " + e.getMessage());
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	/**
	 * Finds a subject by its exact name.
	 *
	 * @param name subject name to search for
	 * @return the matching subject, or {@code null} if none is found
	 * @throws ApplicationException if the database operation fails
	 */
	public SubjectBean findByName(String name) throws ApplicationException {

		return findByUniqueColumn("NAME", name);
	}

	/**
	 * Builds the SQL conditions used to filter subjects by populated bean fields.
	 *
	 * @param bean subject fields to use as filters
	 * @return SQL conditions beginning with {@code AND}, or an empty string
	 */
	@Override
	public String getWhereClause(SubjectBean bean) {

		StringBuffer whereClause = new StringBuffer();

		if (bean.getId() > 0) {
			whereClause.append(" AND ID = " + bean.getId());
		}

		if (bean.getName() != null && bean.getName().length() > 0) {
			whereClause.append(" AND NAME LIKE '" + bean.getName() + "%'");
		}

		if (bean.getDescription() != null && bean.getDescription().length() > 0) {
			whereClause.append(" AND DESCRIPTION LIKE '" + bean.getDescription() + "%'");
		}

		if (bean.getCourseId() > 0) {
			whereClause.append(" AND COURSE_ID = " + bean.getCourseId());
		}

		return whereClause.toString();
	}

	/**
	 * Returns the database table used for subject records.
	 *
	 * @return the subject table name
	 */
	@Override
	public String getTable() {
		return "ST_SUBJECT";
	}

	/**
	 * Creates an empty subject bean.
	 *
	 * @return a new {@link SubjectBean}
	 */
	@Override
	public SubjectBean getBean() {
		return new SubjectBean();
	}
}
