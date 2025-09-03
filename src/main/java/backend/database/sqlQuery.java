package backend.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class sqlQuery {
    public static Connection getConnection()
    {
        Connection con= null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root", "ay704321.");
            
            
        }
        catch(Exception e){
            System.out.println("Sql Error" +e);
        }
        return con;
    }
    
    public static int save(EmpData emp){
        int status = 0;
        try{
            Connection con = sqlQuery.getConnection();
            PreparedStatement ps=con.prepareStatement(
                    "insert into data(name, password, email, country) values (?,?,?,?)");
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getPassword());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getCountry());
            
            status = ps.executeUpdate();
            
            con.close();
        }
        catch(SQLException error){
            System.out.println("Sql save Error" +error);
        }
        return status;
    }
    
    public static int update(EmpData e){
        int status= 0;
        
        try {
            Connection con= getConnection();
            PreparedStatement ps=con.prepareStatement(  
                     "update data set name=?,password=?,email=?,country=? where id=?");  
            ps.setString(1,e.getName());  
            ps.setString(2,e.getPassword());  
            ps.setString(3,e.getEmail());  
            ps.setString(4,e.getCountry());  
            ps.setInt(5,e.getId());  

            status=ps.executeUpdate();  

            con.close();  
        } 
        catch (SQLException error)
        {
            System.out.println("Sql update Error" +error);
        }
        return status;
    }
    
    public static int delete(int id){
        int status= 0;
        
        try {
            Connection con= getConnection();
            PreparedStatement ps=con.prepareStatement("delete from data where id=?");  
            ps.setInt(1,id);    

            status=ps.executeUpdate();  

            con.close();  
        } 
        catch (Exception error)
        {
            System.out.println("Sql delete Error" +error);
        }
        return status;
    }
    
    public static List<EmpData> getAllEmployee(){
        List<EmpData> list;
        list = new ArrayList<EmpData>();
        
        try {
            Connection con=sqlQuery.getConnection();  
            PreparedStatement ps=con.prepareStatement("select * from data");
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                EmpData e = new EmpData();
                e.setId(rs.getInt(1));
                e.setName(rs.getString(2));
                e.setPassword(rs.getString(3));
                e.setEmail(rs.getString(4));
                e.setCountry(rs.getString(5));
                
                list.add(e);
            }
            con.close();
        } 
        catch (SQLException e) {
        }
        
        return list;
    }
    
    public static EmpData getEmployeeId(int id){
        EmpData e = new EmpData();
        
        try {
            Connection con = sqlQuery.getConnection();
            PreparedStatement ps=con.prepareStatement("select * from data where id=?");  
            ps.setInt(1,id);  
            ResultSet rs=ps.executeQuery();  
            if(rs.next()){  
                e.setId(rs.getInt(1));  
                e.setName(rs.getString(2));  
                e.setPassword(rs.getString(3));  
                e.setEmail(rs.getString(4));  
                e.setCountry(rs.getString(5));  
            }  
            con.close();  
        }catch(Exception ex){ex.printStackTrace();}  
          
        return e;
    }
}
