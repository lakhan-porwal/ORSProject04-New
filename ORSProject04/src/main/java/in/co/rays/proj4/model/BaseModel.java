package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.co.rays.proj4.bean.BaseBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DatabaseException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

/**
 * Defines common persistence operations for model classes backed by a
 * {@link BaseBean} type.
 *
 * @param <T> bean type managed by this model
 * @author Lakhan Porwal
 */
public abstract class BaseModel<T extends BaseBean> {

	/**
	 * Inserts a bean into the model's table.
	 *
	 * @param bean bean data to insert
	 * @return the generated record ID
	 * @throws ApplicationException      if the database operation fails
	 * @throws DuplicateRecordException if the record conflicts with an existing record
	 */
	public abstract long add(T bean) throws ApplicationException, DuplicateRecordException;

	/**
	 * Updates a bean in the model's table.
	 *
	 * @param bean bean data containing the ID and updated values
	 * @throws ApplicationException      if the database operation fails
	 * @throws DuplicateRecordException if the record conflicts with an existing record
	 */
	public abstract void update(T bean) throws ApplicationException, DuplicateRecordException;

	/**
	 * Builds the SQL filter conditions for the supplied bean.
	 *
	 * @param bean bean fields to use as filters
	 * @return SQL conditions used by {@link #search(BaseBean, int, int)}
	 */
	public abstract String getWhereClause(T bean);

	/**
	 * Returns the database table managed by this model.
	 *
	 * @return database table name
	 */
	public abstract String getTable();

	/**
	 * Creates an empty bean of the model's bean type.
	 *
	 * @return a new bean instance
	 */
	public abstract T getBean();

	/**
	 * Retrieves the next record ID based on the largest current ID in the table.
	 *
	 * @return the next record ID
	 * @throws DatabaseException if the database query fails
	 */
	public Integer nextPK() throws DatabaseException {

		Connection conn = null;
		int pk = 0;

		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("SELECT MAX(ID) FROM " + getTable());

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				pk = rs.getInt(1);
			}

			rs.close();
			pstmt.close();

		} catch (SQLException e) {
			throw new DatabaseException("Exception : Exception in getting PK");

		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return pk + 1;
	}

	/**
	 * Deletes a record by its ID.
	 *
	 * @param id ID of the record to delete
	 * @throws DatabaseException if the delete operation fails
	 */
	public void delete(int id) throws DatabaseException {

		Connection conn = null;

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("DELETE FROM " + getTable() + " WHERE ID = ?");

			pstmt.setInt(1, id);

			int i = pstmt.executeUpdate();

			conn.commit();

			System.out.println("Record deleted: " + i);

			pstmt.close();

		} catch (SQLException e) {

			JDBCDataSource.trnRollBack(conn);

			throw new DatabaseException("Exception : Exception in DELETE RECORD");

		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	/**
	 * Finds a record by its primary key.
	 *
	 * @param pk primary key to search for
	 * @return the matching bean, or {@code null} if none is found
	 * @throws ApplicationException if the database operation fails
	 */
	public T findByPK(long pk) throws ApplicationException {

		Connection conn = null;
		T bean = null;

		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM " + getTable() + " WHERE ID = ?");

			pstmt.setLong(1, pk);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				bean = getBean();
				bean.setResultSet(rs);
			}

			rs.close();
			pstmt.close();

		} catch (Exception e) {

			throw new ApplicationException("Exception : Exception in getting record by PK");

		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean;
	}

	/**
	 * Finds the first record matching a unique column value.
	 *
	 * @param column database column name to search
	 * @param value value to match
	 * @return the matching bean, or {@code null} if none is found
	 * @throws ApplicationException if the database operation fails
	 */
	public T findByUniqueColumn(String column, String value) throws ApplicationException {

		Connection conn = null;
		T bean = null;

		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn
					.prepareStatement("SELECT * FROM " + getTable() + " WHERE " + column + " = ?");

			pstmt.setString(1, value);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				bean = getBean();
				bean.setResultSet(rs);
			}

			rs.close();
			pstmt.close();

		} catch (Exception e) {

			throw new ApplicationException("Exception : Exception in findByUniqueColumn");

		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean;
	}

	/**
	 * Searches for records matching the supplied bean fields, with optional
	 * pagination.
	 *
	 * @param bean bean fields to use as filters
	 * @param pageNo one-based page number when pagination is enabled
	 * @param pageSize maximum number of records per page; non-positive disables pagination
	 * @return matching records
	 * @throws ApplicationException if the database operation fails
	 */
	public List<T> search(T bean, int pageNo, int pageSize) throws ApplicationException {

		ArrayList<T> list = new ArrayList<T>();

		Connection conn = null;

		StringBuffer sql = new StringBuffer("SELECT * FROM " + getTable() + " WHERE 1=1");

		sql.append(getWhereClause(bean));

		if (pageSize > 0) {
			int offset = (pageNo - 1) * pageSize;
			sql.append(" LIMIT " + offset + ", " + pageSize);
		}

		System.out.println("SQL ===> " + sql);

		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement(sql.toString());

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				T b = getBean();
				b.setResultSet(rs);
				list.add(b);
			}

			rs.close();
			pstmt.close();

		} catch (Exception e) {

			throw new ApplicationException("Exception : Exception in search");

		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return list;
	}

	/**
	 * Returns records from the model's table, with optional pagination.
	 *
	 * @param pageNo one-based page number when pagination is enabled
	 * @param pageSize maximum number of records per page; non-positive disables pagination
	 * @return records from the table
	 * @throws ApplicationException if the database operation fails
	 */
	public List<T> list(int pageNo, int pageSize) throws ApplicationException {

		ArrayList<T> list = new ArrayList<T>();

		Connection conn = null;

		StringBuffer sql = new StringBuffer("SELECT * FROM " + getTable());

		if (pageSize > 0) {
			int offset = (pageNo - 1) * pageSize;
			sql.append(" LIMIT " + offset + ", " + pageSize);
		}

		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement(sql.toString());

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				T bean = getBean();
				bean.setResultSet(rs);
				list.add(bean);
			}

			rs.close();
			pstmt.close();

		} catch (Exception e) {

			throw new ApplicationException("Exception : Exception in getting list of records");

		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return list;
	}

	/**
	 * Returns all records from the model's table without pagination.
	 *
	 * @return all records from the table
	 * @throws ApplicationException if the database operation fails
	 */
	public List<T> list() throws ApplicationException {

		return list(0, 0);
	}
}
