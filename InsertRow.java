/* Question was to insert the following row into Student table with fields rollno, name and branch in the database TESTDB
Roll No:1 || Name: Anu
 */

import java.sql.*;

public class InsertRow {
    public static void main (String args[]) throws ClassNotFoundException {                      
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");                          //This can throw ClassNotFoundException if the MySQL JDBC driver class cannot be found. Since we don't declare it in catch, we just do throws
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/TESTDB","root","root123");
            Statement st=con.createStatement(); 
            st.executeUpdate("CREATE TABLE Student(rollno int,name varchar(15),branch varchar(15))");              // In SQL value type follows value name
            st.executeUpdate("INSERT INTO Student(rollno,name) values(1,'Anu')");                                  // In SQL strings are enclosed in single quotes, not double quotes.
            System.out.println("Data inserted successfully");
            st.close();
            con.close();
            }
        catch(SQLException e){
            System.out.println(e.getMessage());
            }
    }
}