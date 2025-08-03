package nceh.crud;

import java.sql.SQLException;


public class App 
{
    public static void main( String[] args ) throws ClassNotFoundException, SQLException
    {
       
    	
    	ExamPortal ex = new ExamPortal();
    	ex.addExamDetails();
    	ex.addStudent();
    	ex.getResult();
        
    }
}
