package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.util.Date;

public class FacultyBean extends BaseBean {

	private long collegeId;
	private String collegeName;

	private String firstName;
	private String lastName;
	private String email;
	private String mobileNo;
	private String address;
	private String gender;
	private Date dob;

	public long getCollegeId() {
		return collegeId;
	}

	public void setCollegeId(long collegeId) {
		this.collegeId = collegeId;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	@Override
	public String getValue() {
		return firstName + " " + lastName;
	}

	@Override
	public void setResultSet(ResultSet rs) {
		super.setResultSet(rs);

		try {
			setCollegeId(rs.getLong("COLLEGE_ID"));
			setCollegeName(rs.getString("COLLEGE_NAME"));
			setFirstName(rs.getString("FIRST_NAME"));
			setLastName(rs.getString("LAST_NAME"));
			setEmail(rs.getString("EMAIL"));
			setMobileNo(rs.getString("MOBILE_NO"));
			setAddress(rs.getString("ADDRESS"));
			setGender(rs.getString("GENDER"));
			setDob(rs.getDate("DATE_OF_BIRTH"));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
