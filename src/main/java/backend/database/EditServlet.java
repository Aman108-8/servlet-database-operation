package backend.database;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "EditServlet", urlPatterns = {"/EditServlet"})
public class EditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        
        String sid = req.getParameter("id");
        int id=Integer.parseInt(sid);  
        
        PrintWriter out = resp.getWriter();
        //out.println("<h1>Update Employee</h1>");  
        
        EmpData e=sqlQuery.getEmployeeId(id);  
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Employee Registration Status</title>");
        out.println("<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class=\"container\">");
        out.println("<div class=\"content\">");
                
        
        out.println("<h1>Update Employee</h1>");
        out.print("<form action='Editsave' method='post'>");  
        out.print("<table>");  
        out.print("<tr><td></td><td><input type='hidden' name='id' value='"+e.getId()+"'/></td></tr>");  
        out.print("<tr><td class=\"title\">Name:</td><td><input class=\"input-container\" type='text' name='name' value='"+e.getName()+"'/></td></tr>");  
        out.print("<tr><td class=\"title\">Password:</td><td><input class=\"input-container\" type='password' name='password' value='"+e.getPassword()+"'/></td></tr>");  
        out.print("<tr><td class=\"title\">Email:</td><td><input class=\"input-container\" type='email' name='email' value='"+e.getEmail()+"'/></td></tr>");  
        out.print("<tr><td class=\"title\">Country:</td><td>");  
        out.print("<select class=\"input-container\" name='country'>");  
        out.print("<option>India</option>");  
        out.print("<option>USA</option>");  
        out.print("<option>UK</option>");  
        out.print("<option>Other</option>");  
        out.print("</select>");  
        out.print("</td></tr>");
        out.print("</table>"); 
        out.print("<div class=\"button-container\">");
                    out.print("<input type=\"submit\" value=\"update\" class=\"submit-btn\">");
                    out.print("<button onclick=\"window.location.href='index.html'\" class=\"view-btn\">Home</button>");
                out.print("</div>");
        out.print("</form>");  
          
        
        
        out.close();  
    }
    
    
}
