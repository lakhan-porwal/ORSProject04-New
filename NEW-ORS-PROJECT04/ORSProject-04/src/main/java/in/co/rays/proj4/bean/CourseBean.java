package in.co.rays.proj4.bean;

import java.sql.ResultSet;

public class CourseBean extends BaseBean {

	private String name;
	private String description;
	private String duration;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	@Override
	public String getValue() {
		return null;
	}

	@Override
	public void setResultset(ResultSet rs) {

		try {
			setName(rs.getString("NAME"));
			setDescription(rs.getString("DESCRIPTION"));
			setDuration(rs.getString("DURATION"));

		} catch (Exception e) {
			e.printStackTrace();
		}
		super.setResultset(rs);
	}

}
