import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

// This annotation tells the server: "If someone goes to /login, run this file"
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Get the data from the HTML form
        String username = request.getParameter("user");
        String password = request.getParameter("pass");
        
        // 2. Prepare the browser to show HTML
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // 3. Assignment Logic: Check password length
        if (password != null && password.length() < 8) {
            out.println("<html><body>");
            out.println("<h3>Hello " + username + ", your password is weak. Try a strong one.</h3>");
            out.println("<a href='login.html'>Back</a>");
            out.println("</body></html>");
        } else {
            out.println("<html><body>");
            out.println("<h1>Welcome " + username + "</h1>");
            out.println("</body></html>");
        }
    }
}