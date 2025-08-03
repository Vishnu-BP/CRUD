package nceh.crud;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import nceh.utilities.MySqlConnection;
public class ExamPortal 
{
	Scanner sc = new Scanner(System.in);
	void addStudent() throws ClassNotFoundException, SQLException 
	{
		
		Connection conn = MySqlConnection.getConnection();
        String sqlinsert = "insert into student values(?,?,?)";
        System.out.println("connected");
        System.out.println("enter the number of individuals");
        int n = sc.nextInt();
        
        for(int i =1; i<=n; i++)
        {
        System.out.println("enter student usn");
        String usn = sc.next();
        System.out.println("enter te student name");
        String name = sc.next();
        System.out.println("enter te student branch");
        String branch = sc.next();
        
        PreparedStatement st = conn.prepareStatement(sqlinsert);
        
        st.setString(1, usn);
        st.setString(2, name);
        st.setString(3, branch);
        st.executeUpdate();
        }
	}
	
    void addExamDetails() throws ClassNotFoundException, SQLException 
    {
    	Connection conn = MySqlConnection.getConnection();
        String sqlinsert = "insert into exam values(?,?,?,?,?)";
        System.out.println("Connected");
        System.out.println("enter the number of individuals");
        int n = sc.nextInt();
        
        for(int i =1; i<=n; i++)
        {
        System.out.println("Student id");
        int id = sc.nextInt();
        System.out.println("enter student USN");
        String usn = sc.next();
        System.out.println("enter marks in student java");
        int java = sc.nextInt();
        System.out.println("enter marks in student python");
        int python = sc.nextInt();
        
        int tot = java + python;
        
        PreparedStatement st = conn.prepareStatement(sqlinsert);
        
        st.setInt(1, id);
        st.setString(2, usn);
        st.setInt(3, java);
        st.setInt(4, python);
        st.setInt(5, tot);
        st.executeUpdate();
        }
	}
    
    void getResult() throws ClassNotFoundException, SQLException {
    	
    	Connection conn = MySqlConnection.getConnection();
    	String sql = "select * from exam where usn = ?";
    	System.out.println("enter the student usn");
    	String usn = sc.next();
    	PreparedStatement st = conn.prepareStatement(sql);
    	st.setString(1, usn);
    	ResultSet res = st.executeQuery();
    	while (res.next()) {
    		
    		int examid = res.getInt(1);
    		String susn = res.getString(2);
    		int java = res.getInt(3);
    		int python = res.getInt(4);
    		int total = java+python;
    		System.out.println("Exam id \n"+ examid + "USN \n"+susn+"JAVA \n" + java +"PYTHON \n" + python+"total \n" + total);
    		
    	}
    	
    	
    }
}


