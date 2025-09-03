package backend.database;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "Editsave", urlPatterns = {"/Editsave"})
public class EditSave extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {
        resp.setContentType("text/html");
        
        PrintWriter out = resp.getWriter();
        
        
        int id;
        String Name, password, email, country,ids;
        ids = req.getParameter("id");
        
        id = Integer.parseInt(ids);
        Name = req.getParameter("name");
        password = req.getParameter("password");
        email = req.getParameter("email");
        country = req.getParameter("country");
        
        
        EmpData ed= new EmpData();
        ed.setName(Name);
        ed.setPassword(password);
        ed.setEmail(email);
        ed.setCountry(country);
        ed.setId(id);
        
        int status = sqlQuery.update(ed);
        if(status > 0){
            resp.sendRedirect("ViewServlet");  
        }
        
        else{
            out.print("<p>Sorry! unable to save record</p>");
        }
        
        out.close();
    }
}
