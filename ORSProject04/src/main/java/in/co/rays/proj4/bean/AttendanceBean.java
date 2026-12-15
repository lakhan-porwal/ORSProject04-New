package in.co.rays.proj4.bean;

import java.sql.Date;
import java.sql.ResultSet;

public class AttendanceBean extends BaseBean {

	private long studentId;
	private Date date;
	private String status;
	private String remarks;

	public long getStudentId() {
		return studentId;
	}

	public void setStudentId(long studentId) {
		this.studentId = studentId;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String getValue() {
		return status;
	}

	@Override
	public void setResultSet(ResultSet rs) {
		super.setResultSet(rs);

		try {

			setStudentId(rs.getLong("STUDENT_ID"));
			setDate(rs.getDate("DATE"));
			setStatus(rs.getString("STATUS"));
			setRemarks(rs.getString("REMARKS"));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
