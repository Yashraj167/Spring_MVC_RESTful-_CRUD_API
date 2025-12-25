package com.jsp.springmvcdatajpa.config;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class StudCustomid implements IdentifierGenerator{

	@Override
	public Object generate(SharedSessionContractImplementor session, Object arg1) {
		String prefix="STU_";
		int suffix = 0;
		JdbcConnectionAccess access = session.getJdbcConnectionAccess();
		try {
			Connection conn = access.obtainConnection();
			Statement st = conn.createStatement();
			
			String sql = "SELECT nextVal('stud_id_seq')";
			ResultSet rs = st.executeQuery(sql);
			while(rs.next())
				suffix = rs.getInt(1);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return prefix+suffix;
	}

}
