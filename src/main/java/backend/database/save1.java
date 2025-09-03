package backend.database;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/saveServlet")
public class save1 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        
        String Name, password, email, country;
        Name = req.getParameter("name");
        password = req.getParameter("password");
        email = req.getParameter("email");
        country = req.getParameter("country");
        
        EmpData ed = new EmpData();
        ed.setName(Name);
        ed.setPassword(password);
        ed.setEmail(email);
        ed.setCountry(country);
        
        int status = sqlQuery.save(ed);
        
        // Start of HTML response with styling
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Employee Registration Status</title>");
        out.println("<meta http-equiv='Content-Type' content='text/html; charset=UTF-8'>");
        out.println("<link rel='stylesheet' href='style-response.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        
        if(status > 0){
            out.println("<div class='success-icon'>✓</div>");
            out.println("<h1>Registration Successful</h1>");
            out.println("<p class='message'><span class='success'>Record Saved Successfully!</span><br>Employee details have been added to the database.</p>");
            out.println("<a href='index.html' class='btn'>Add Another Employee</a>");
        } else {
            out.println("<div class='success-icon' style='color: #f44336;'>✗</div>");
            out.println("<h1>Registration Failed</h1>");
            out.println("<p class='message'><span style='color: #f44336; font-weight: bold; font-size: 20px;'>Sorry! Unable to save record</span><br>Please try again later.</p>");
            out.println("<a href='index.html' class='btn' style='background-color: #f44336; box-shadow: 0 4px 10px rgba(244, 67, 54, 0.3);'>Try Again</a>");
        }
        
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
        
        out.close();
    }
}