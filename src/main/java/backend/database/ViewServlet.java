package backend.database;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        
        List<EmpData> list = sqlQuery.getAllEmployee();
        
        PrintWriter out = resp.getWriter();
        
        
        out.print("<form action='SpecificEmployee' method='post'>");  
        out.print("<table>");  
        out.print("<tr><td><input type='text' name='SpecificEmployee'/></td><td><input type='submit' value='find'/></td></tr>");
        out.print("</table>");  
        out.print("</form>"); 
        
        out.print("<button onclick=\"window.location.href='ViewServlet'\">Reset</button>");

        
        
        out.print("<table border='1' width='100%'>");
        out.print("<tr>"
        + "<th>Id</th>"
        + "<th>Name</th>"
        + "<th>Password</th>"
        + "<th>Email</th>"
        + "<th>Country</th>"
        + "<th>Edit</th>"
        + "<th>Delete</th>"
        + "</tr>");

        for (EmpData e : list) {
            out.print("<tr>"
            + "<td>" + e.getId() + "</td>"
            + "<td>" + e.getName() + "</td>"
            + "<td>" + e.getPassword() + "</td>"
            + "<td>" + e.getEmail() + "</td>"
            + "<td>" + e.getCountry() + "</td>"
            + "<td><a href='EditServlet?id=" + e.getId() + "'>edit</a></td>"
            + "<td><a href='DeleteServlet?id=" + e.getId() + "'>delete</a></td>"
            + "</tr>");
        }

        out.print("</table>");  
        out.print("<button onclick=\"window.location.href='index.html'\">Add</button>");
        out.close();
        
        
    }
}
