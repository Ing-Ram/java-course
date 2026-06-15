package practice;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BusinessDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BusinessDAO dao = new BusinessDAO();
		List<Business> business_sf;
		try {
			business_sf = dao.getAll();
			System.out.println("Total Count: " + business_sf.size() + " records");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		

	}

}
