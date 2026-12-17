package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.AttendanceBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

/**
 * Provides database operations for student attendance records.
 *
 * @author Lakhan Porwal
 */
public class AttendanceModel extends BaseModel<AttendanceBean> {

	/**
	 * Inserts an attendance record.
	 *
	 * @param bean attendance data to insert
	 * @return the generated attendance ID
	 * @throws ApplicationException      if the database operation fails
	 * @throws DuplicateRecordException if a duplicate record is detected
	 */
	@Override
	public long add(AttendanceBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;
		long pk = 0;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			pk = nextPK();

			String sql = "INSERT INTO ST_ATTENDANCE VALUES(?,?,?,?,?,?,?,?,?)";

			pstmt = conn.prepareStatement(sql);

			pstmt.setLong(1, pk);
			pstmt.setLong(2, bean.getStudentId());
			pstmt.setDate(3, bean.getDate());
			pstmt.setString(4, bean.getStatus());
			pstmt.setString(5, bean.getRemarks());
			pstmt.setString(6, bean.getCreatedBy());
			pstmt.setString(7, bean.getModifiedBy());
			pstmt.setTimestamp(8, bean.getCreatedDateTime());
			pstmt.setTimestamp(9, bean.getModifiedDateTime());

			pstmt.executeUpdate();

			conn.commit();

			bean.setId(pk);

		} catch (Exception e) {

			try {
				if (conn != null) {
					conn.rollback();
				}
			} catch (SQLException ex) {
				throw new ApplicationException("Attendance add rollback exception " + ex.getMessage());
			}

			throw new ApplicationException("Exception in adding Attendance " + e.getMessage());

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
	 * Updates an existing attendance record.
	 *
	 * @param bean attendance data containing the ID and updated values
	 * @throws ApplicationException      if the database operation fails
	 * @throws DuplicateRecordException if a duplicate record is detected
	 */
	@Override
	public void update(AttendanceBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {

			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			String sql = "UPDATE ST_ATTENDANCE SET " + "STUDENT_ID=?, ATTENDANCE_DATE=?, STATUS=?, REMARKS=?, "
					+ "MODIFIED_BY=?, MODIFIED_DATETIME=? WHERE ID=?";

			pstmt = conn.prepareStatement(sql);

			pstmt.setLong(1, bean.getStudentId());
			pstmt.setDate(2, bean.getDate());
			pstmt.setString(3, bean.getStatus());
			pstmt.setString(4, bean.getRemarks());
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
				throw new ApplicationException("Attendance update rollback exception " + ex.getMessage());
			}

			throw new ApplicationException("Exception in updating Attendance " + e.getMessage());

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
	 * Finds an attendance record by student ID.
	 *
	 * @param studentId ID of the student
	 * @return the matching attendance record, or {@code null} if none is found
	 * @throws ApplicationException if the database operation fails
	 */
	public AttendanceBean findByStudentId(long studentId) throws ApplicationException {

		return findByUniqueColumn("STUDENT_ID", String.valueOf(studentId));
	}

	/**
	 * Builds SQL conditions from the populated attendance fields.
	 *
	 * @param bean attendance fields to use as filters; may be {@code null}
	 * @return SQL conditions beginning with {@code AND}, or an empty string
	 */
	@Override
	public String getWhereClause(AttendanceBean bean) {

		StringBuffer sql = new StringBuffer();

		if (bean != null) {

			if (bean.getId() > 0) {
				sql.append(" AND ID = " + bean.getId());
			}

			if (bean.getStudentId() > 0) {
				sql.append(" AND STUDENT_ID = " + bean.getStudentId());
			}

			if (bean.getDate() != null) {
				sql.append(" AND ATTENDANCE_DATE = '" + bean.getDate() + "'");
			}

			if (bean.getStatus() != null && bean.getStatus().length() > 0) {
				sql.append(" AND STATUS = '" + bean.getStatus() + "'");
			}

			if (bean.getRemarks() != null && bean.getRemarks().length() > 0) {
				sql.append(" AND REMARKS LIKE '" + bean.getRemarks() + "%'");
			}
		}

		return sql.toString();
	}

	/**
	 * Returns the database table used for attendance records.
	 *
	 * @return the attendance table name
	 */
	@Override
	public String getTable() {
		return "ST_ATTENDANCE";
	}

	/**
	 * Creates an empty attendance bean.
	 *
	 * @return a new {@link AttendanceBean}
	 */
	@Override
	public AttendanceBean getBean() {
		return new AttendanceBean();
	}

}
