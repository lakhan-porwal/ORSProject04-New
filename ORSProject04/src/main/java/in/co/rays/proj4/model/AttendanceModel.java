package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import in.co.rays.proj4.bean.AttendanceBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

public class AttendanceModel extends BaseModel<AttendanceBean> {

	@Override
	public long add(AttendanceBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;
		long pk = 0;

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			pk = nextPK();

			pstmt = conn.prepareStatement("INSERT INTO ST_ATTENDANCE "
					+ "(ID, STUDENT_ID, DATE, STATUS, REMARKS, CREATED_BY, MODIFIED_BY, CREATED_DATETIME, MODIFIED_DATETIME) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");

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

		} catch (Exception e) {
			try {
				if (conn != null) {
					conn.rollback();
				}
			} catch (SQLException ex) {
				throw new ApplicationException("Attendance add rollback exception: " + ex.getMessage());
			}

			throw new ApplicationException("Exception in adding Attendance: " + e.getMessage());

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

	@Override
	public void update(AttendanceBean bean) throws ApplicationException, DuplicateRecordException {

		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			pstmt = conn.prepareStatement(
					"UPDATE ST_ATTENDANCE SET STUDENT_ID=?, DATE=?, STATUS=?, REMARKS=? MODIFIED_BY=?, MODIFIED_DATETIME=? WHERE ID=? ");

			pstmt.setLong(1, bean.getStudentId());
			pstmt.setDate(2, bean.getDate());
			pstmt.setString(3, bean.getStatus());
			pstmt.setString(4, bean.getRemarks());
			pstmt.setString(5, bean.getModifiedBy());
			pstmt.setTimestamp(6, bean.getModifiedDateTime());
			pstmt.setLong(7, bean.getId());

			pstmt.executeUpdate();

			conn.setAutoCommit(false);

		} catch (Exception e) {

			try {
				if (conn != null) {
					conn.rollback();
				}
			} catch (SQLException ex) {
				throw new ApplicationException("Attendance update rollback exception: " + ex.getMessage());
			}

			throw new ApplicationException("Exception in updating Attendance: " + e.getMessage());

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

	@Override
	public String getWhereClause(AttendanceBean bean) {
		return null;
	}

	@Override
	public String getTable() {
		return null;
	}

	@Override
	public AttendanceBean getBean() {
		return null;
	}

}
