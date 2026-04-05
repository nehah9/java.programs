import java.sql.*;
public class JdbcConnection1 {
    public static void main(String args[]) throws Exception{
        //register the driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        //get connection
        String url,username,password;
        //create database-->create database jdbcdb;
        //password :root
        //
        url="jdbc:mysql://localhost:3306/jdbcdb";
        username="root";
        password="root";
        Connection con=DriverManager.getConnection(url,username,password);
        if(con!=null)
        {
            System.out.println("Connected Successfully");
        }
        else{
            System.out.println("Connection Failed");
        }
        //create statemnet object
    Statement st=con.createStatement();
    //execute a query
    //executeUpdate-->CREATE,INSERT,UPDATE,DELETE,ALTER
    //executeQuery-->SELECT
    //execute
    //String query="CREATE TABLE student("+
    //            "id int,"+
    //           "name varchar(150),"+
    //           "branch varchar(150))";
    //st.executeUpdate(query);
    //System.out.println("Table created");
    // String query1="INSERT INTO student VALUES(1,'Kalyani','AIML')";
    // String query2="INSERT INTO student VALUES(2,'Satya','DS')";
    // st.executeUpdate(query1);
    // st.executeUpdate(query2);
    // System.out.println("Data Inserted");
String query1="SELECT * FROM student";
        ResultSet res=st.executeQuery(query1);
        System.out.println("ID\tNAME\tBRANCH");
        while(res.next())
        {
            System.out.println(res.getInt("ID")+"\t"+res.getString("name")+"\t"+res.getString("branch"));
        }
    //close the connection
    con.close();
    }
}
