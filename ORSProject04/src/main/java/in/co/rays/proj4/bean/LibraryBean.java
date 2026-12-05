package in.co.rays.proj4.bean;

import java.sql.ResultSet;

public class LibraryBean extends BaseBean {

	private String libraryName;
	private String address;
	private int totalBooks;
	private String contactNo;

	public String getLibraryName() {
		return libraryName;
	}

	public void setLibraryName(String libraryName) {
		this.libraryName = libraryName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getTotalBooks() {
		return totalBooks;
	}

	public void setTotalBooks(int totalBooks) {
		this.totalBooks = totalBooks;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	@Override
	public String getValue() {
		return libraryName;
	}

	@Override
	public void setResultSet(ResultSet rs) {
		super.setResultSet(rs);

		try {
			setLibraryName(rs.getString("NAME"));
			setAddress(rs.getString("ADDRESS"));
			setTotalBooks(rs.getInt("TOTAL_BOOKS"));
			setContactNo(rs.getString("CONTACT_NO"));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
