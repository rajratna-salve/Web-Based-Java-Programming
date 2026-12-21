package example.beans;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DepartmentDao implements DaoInterface<Department, Integer>{

	@Override
	public Department getById(Integer id) {
		// TODO Auto-generated method stub
		Department FoundDept =null;
		String sqlQuery ="select dname,loc from dept where deptno = ?" ;
		
		try(
				
				Connection conn  = JdbcUtils.obtainConnection();
				PreparedStatement pstmt =conn.prepareStatement(sqlQuery)
				){
			
			pstmt.setInt(1, id);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {//If found
				//Fetch the date and build Dept object using the same
				
				 String dname = rs.getString(1);
	                String loc = rs.getString(2);
	       

	                FoundDept = new Department(id, dname, loc);		
			}
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		
		
		
		return FoundDept;
	} 
	

}
